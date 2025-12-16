import React from 'react';
import {Typography, Stack, TextField, Button, MenuItem, Grid} from '@mui/material';
import {GOVERNMENTS_FILTER} from "./CityFormDialog.jsx";

export default function CitiesFilters({ filters, onChange, onApply }) {
    const handleFieldChange = (field) => (event) => {
        onChange({
            ...filters,
            [field]: event.target.value,
        });
    };
    const handleAgglomerationChange = (type) => (event) => {
        let v = event.target.value;
        if (v.includes('.')) {
            const [int, frac] = v.split('.');
            v = int + '.' + frac.slice(0, 5);
        }
        if(type === 'min') {
            onChange({
                ...filters,
                agglomerationMin: v,
            });
        } else if (type === 'max') {
            onChange({
                ...filters,
                agglomerationMax: v,
            });
        }
    };
    return (
        <>
            <Typography variant="subtitle1" gutterBottom>
                Фильтры
            </Typography>
            <Grid container spacing={2} mb={2}>
                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Имя содержит"
                        value={filters.name}
                        onChange={handleFieldChange('name')}
                        size="small"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Население от"
                        value={filters.popMin}
                        onChange={handleFieldChange('popMin')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Население до"
                        value={filters.popMax}
                        onChange={handleFieldChange('popMax')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Площадь от"
                        value={filters.areaMin}
                        onChange={handleFieldChange('areaMin')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Площадь до"
                        value={filters.areaMax}
                        onChange={handleFieldChange('areaMax')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Высота от"
                        value={filters.metersAboveSeaLevel}
                        onChange={handleFieldChange('metersAboveSeaLevelMin')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Высота до"
                        value={filters.metersAboveSeaLevelMax}
                        onChange={handleFieldChange('metersAboveSeaLevelMax')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Агломерация от"
                        value={filters.agglomerationMin}
                        onChange={handleAgglomerationChange('min')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Агломерация до"
                        value={filters.agglomerationMax}
                        onChange={handleAgglomerationChange('max')}
                        size="small"
                        type="number"
                        fullWidth
                    />
                </Grid>

                <Grid item xs={12} sm={6} md={4}>
                    <TextField
                        label="Форма правления"
                        select
                        value={filters.government}
                        onChange={handleFieldChange('government')}
                        size="small"
                        fullWidth
                        sx={{ minWidth: 200 }}
                    >
                        {GOVERNMENTS_FILTER.map((g) => (
                            <MenuItem key={g} value={g}>
                                {g}
                            </MenuItem>
                        ))}
                    </TextField>
                </Grid>

                <Grid item xs={12}>
                    <Button variant="contained" onClick={onApply} fullWidth>
                        Применить
                    </Button>
                </Grid>
            </Grid>

        </>
    );
}
