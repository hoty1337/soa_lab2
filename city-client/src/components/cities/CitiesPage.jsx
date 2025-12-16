import React, { useEffect, useState } from 'react';
import { Box, Paper, Typography, Alert, Button } from '@mui/material';
import {
    fetchCitiesPage,
    createCity,
    updateCity,
    deleteCity,
} from '../../api/citiesApi';
import CitiesFilters from './CitiesFilters';
import CitiesTable from './CitiesTable';
import CityFormDialog, { emptyCityForm } from './CityFormDialog';

export default function CitiesPage() {
    const [cities, setCities] = useState([]);
    const [page, setPage] = useState(0);   // 0-based для MUI
    const [size, setSize] = useState(10);
    const [totalElements, setTotalElements] = useState(0);

    const [sort, setSort] = useState([]);  // ["name", "-population"]

    const [filters, setFilters] = useState({
        name: '',
        popMin: '',
        popMax: '',
        government: '',
        areaMin: '',
        areaMax: '',
        metersAboveSeaLevelMin: '',
        metersAboveSeaLevelMax: '',
        agglomerationMin: '',
        agglomerationMax: '',
    });

    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    const [dialogOpen, setDialogOpen] = useState(false);
    const [form, setForm] = useState(emptyCityForm);

    function extractError(e, fallback = 'Ошибка') {
        const data = e.response?.data;
        if (data) {
            if (typeof data === 'string') {
                if (data.trim().startsWith('<')) {
                    const text = data
                        .replace(/<[^>]+>/g, ' ')
                        .replace(/\s+/g, ' ')
                        .trim();
                    return text || fallback;
                }
                try {
                    const parsed = JSON.parse(data);
                    return buildMessageFromParsed(parsed, fallback);
                } catch {
                    return data;
                }
            }

            return buildMessageFromParsed(data, fallback);
        }

        let msg = typeof e.message === 'string' ? e.message : '';

        if (msg) {
            const jsonStart = msg.indexOf('{');
            if (jsonStart !== -1) {
                const jsonPart = msg.slice(jsonStart);
                try {
                    const parsed = JSON.parse(jsonPart);
                    return buildMessageFromParsed(parsed, fallback);
                } catch {
                    msg = msg.slice(0, jsonStart);
                }
            }

            const htmlIndex = msg.indexOf('<html');
            if (htmlIndex !== -1) {
                msg = msg.slice(0, htmlIndex);
            }
            return msg.trim() || fallback;
        }

        return fallback;
    }

    function buildMessageFromParsed(parsed, fallback) {
        const base =
            parsed.message ||
            parsed.error ||
            fallback;

        const details =
            Array.isArray(parsed.details) && parsed.details.length
                ? parsed.details.join('; ')
                : '';

        return details ? `${base}: ${details}` : base;
    }


    const buildFilterObject = () => {
        const f = {};
        if (filters.name.trim()) {
            f.name = { contains: filters.name.trim() };
        }
        if (filters.popMin) {
            f.population = f.population || {};
            f.population.gte = Number(filters.popMin);
        }
        if (filters.popMax) {
            f.population = f.population || {};
            f.population.lte = Number(filters.popMax);
        }
        if (filters.government) {
            f.government = { contains: filters.government };
        }
        if (filters.areaMin) {
            f.area = f.area || {};
            f.area.gte = Number(filters.areaMin);
        }
        if (filters.areaMax) {
            f.area = f.area || {};
            f.area.lte = Number(filters.areaMax);
        }
        if (filters.metersAboveSeaLevelMin) {
            f.metersAboveSeaLevel = f.metersAboveSeaLevel || {};
            f.metersAboveSeaLevel.gte = Number(filters.metersAboveSeaLevelMin);
        }
        if (filters.metersAboveSeaLevelMax) {
            f.metersAboveSeaLevel = f.metersAboveSeaLevel || {};
            f.metersAboveSeaLevel.lte = Number(filters.metersAboveSeaLevelMax);
        }
        if (filters.agglomerationMin) {
            f.agglomeration = f.agglomeration || {};
            f.agglomeration.gte = Number(filters.agglomerationMin);
        }
        if (filters.agglomerationMax) {
            f.agglomeration = f.agglomeration || {};
            f.agglomeration.lte = Number(filters.agglomerationMax);
        }
        return Object.keys(f).length > 0 ? f : null;
    };

    const loadCities = async () => {
        setLoading(true);
        setError(null);

        try {
            const data = await fetchCitiesPage({
                page: page + 1,
                size,
                sort,
                filters: buildFilterObject(),
            });
            setCities(data.data || []);
            setTotalElements(data.totalElements ?? (data.content?.length || 0));
        } catch (e) {
            console.error(e);
            setError(extractError(e, 'Ошибка загрузки городов'));
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadCities();
    }, [page, size, JSON.stringify(sort)]);

    const handleApplyFilters = () => {
        setPage(0);
        loadCities();
    };

    const handleOpenCreate = () => {
        setForm(emptyCityForm);
        setDialogOpen(true);
    };

    const handleOpenEdit = (city) => {
        setForm({
            id: city.id,
            name: city.name || '',
            x: city.coordinates?.x ?? '',
            y: city.coordinates?.y ?? '',
            area: city.area ?? '',
            population: city.population ?? '',
            metersAboveSeaLevel: city.metersAboveSeaLevel ?? '',
            telephoneCode: city.telephoneCode ?? '',
            agglomeration: city.agglomeration ?? '',
            government: city.government || '',
            governorName: city.governor?.name || '',
        });
        setDialogOpen(true);
    };

    const handleSubmitForm = async (formData) => {
        setError(null);

        const dto = {
            name: formData.name,
            coordinates: {
                x: Number(formData.x),
                y: Number(formData.y),
            },
            area: Number(formData.area),
            population: Number(formData.population),
            metersAboveSeaLevel:
                formData.metersAboveSeaLevel === ''
                    ? null
                    : Number(formData.metersAboveSeaLevel),
            telephoneCode: Number(formData.telephoneCode),
            agglomeration:
                formData.agglomeration === ''
                    ? null
                    : Number(formData.agglomeration),
            government: formData.government,
            governor: {
                name: formData.governorName,
            },
        };

        try {
            if (formData.id == null) {
                await createCity(dto);
            } else {
                await updateCity(formData.id, dto);
            }
            setDialogOpen(false);
            await loadCities();
        } catch (e) {
            console.error(e);
            setError(extractError(e, 'Ошибка сохранения города'));
        }
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Точно удалить город?')) return;
        setError(null);
        try {
            await deleteCity(id);
            await loadCities();
        } catch (e) {
            console.error(e);
            setError(extractError(e, 'Ошибка удаления города'));
        }
    };

    return (
        <Box>
            <Typography variant="h5" gutterBottom>
                Города
            </Typography>

            <Paper sx={{ p: 2, mb: 2 }}>
                <CitiesFilters
                    filters={filters}
                    onChange={setFilters}
                    onApply={handleApplyFilters}
                />

                <Box
                    display="flex"
                    justifyContent="space-between"
                    alignItems="center"
                    mb={1}
                >
                    <Typography variant="subtitle1">Список городов</Typography>
                    <Button variant="contained" onClick={handleOpenCreate}>
                        Создать город
                    </Button>
                </Box>

                {error && (
                    <Alert severity="error" sx={{ mb: 1 }}>
                        {error}
                    </Alert>
                )}

                <CitiesTable
                    cities={cities}
                    loading={loading}
                    page={page}
                    size={size}
                    totalElements={totalElements}
                    onPageChange={setPage}
                    onSizeChange={setSize}
                        sort={sort}
                    onSortChange={setSort}
                    onEdit={handleOpenEdit}
                    onDelete={handleDelete}
                />
            </Paper>

            <CityFormDialog
                open={dialogOpen}
                form={form}
                onChange={setForm}
                onClose={() => setDialogOpen(false)}
                onSubmit={handleSubmitForm}
            />
        </Box>
    );
}
