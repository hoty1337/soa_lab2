import React from 'react';
import {
    Table,
    TableHead,
    TableRow,
    TableCell,
    TableBody,
    TablePagination,
    Typography,
    IconButton,
} from '@mui/material';
import { Edit, Delete } from '@mui/icons-material';

function toggleSortArray(prevSort, field) {
    const existing = prevSort.find((s) => s === field || s === '-' + field);
    let direction = 'asc';
    if (existing === field) direction = 'desc';
    if (existing === '-' + field) direction = 'none';

    const rest = prevSort.filter((s) => s !== field && s !== '-' + field);

    if (direction === 'none') return rest;
    if (direction === 'asc') return [field, ...rest];
    if (direction === 'desc') return ['-' + field, ...rest];
    return rest;
}

export default function CitiesTable({
                                        cities,
                                        loading,
                                        page,
                                        size,
                                        totalElements,
                                        onPageChange,
                                        onSizeChange,
                                        sort,
                                        onSortChange,
                                        onEdit,
                                        onDelete,
                                    }) {
    const handleChangePage = (_, newPage) => {
        onPageChange(newPage);
    };

    const handleChangeRowsPerPage = (event) => {
        onSizeChange(parseInt(event.target.value, 10));
        onPageChange(0);
    };

    const handleSortClick = (field) => {
        onSortChange((prev) => toggleSortArray(prev, field));
        onPageChange(0);
    };

    if (loading) {
        return <Typography>Загрузка...</Typography>;
    }

    return (
        <>
            <Table size="small">
                <TableHead>
                    <TableRow>
                        <TableCell onClick={() => handleSortClick('id')}>ID</TableCell>
                        <TableCell onClick={() => handleSortClick('name')}>Имя</TableCell>
                        <TableCell>Координаты</TableCell>
                        <TableCell onClick={() => handleSortClick('population')}>Население</TableCell>
                        <TableCell onClick={() => handleSortClick('area')}>Площадь</TableCell>
                        <TableCell onClick={() => handleSortClick('metersAboveSeaLevel')}>Высота</TableCell>
                        <TableCell onClick={() => handleSortClick('telephoneCode')}>Тел. код</TableCell>
                        <TableCell onClick={() => handleSortClick('agglomeration')}>Агломерация</TableCell>
                        <TableCell>Правительство</TableCell>
                        <TableCell>Губернатор</TableCell>
                        <TableCell align="right">Действия</TableCell>
                    </TableRow>
                </TableHead>
                <TableBody>
                    {cities.map((c) => (
                        <TableRow key={c.id}>
                            <TableCell>{c.id}</TableCell>
                            <TableCell>{c.name}</TableCell>
                            <TableCell>
                                {c.coordinates
                                    ? `x=${c.coordinates.x}, y=${c.coordinates.y}`
                                    : '-'}
                            </TableCell>
                            <TableCell>{c.population}</TableCell>
                            <TableCell>{c.area}</TableCell>
                            <TableCell>{c.metersAboveSeaLevel}</TableCell>
                            <TableCell>{c.telephoneCode}</TableCell>
                            <TableCell>{c.agglomeration}</TableCell>
                            <TableCell>{c.government}</TableCell>
                            <TableCell>{c.governor?.name}</TableCell>
                            <TableCell align="right">
                                <IconButton size="small" onClick={() => onEdit(c)}>
                                    <Edit fontSize="small" />
                                </IconButton>
                                <IconButton
                                    size="small"
                                    color="error"
                                    onClick={() => onDelete(c.id)}
                                >
                                    <Delete fontSize="small" />
                                </IconButton>
                            </TableCell>
                        </TableRow>
                    ))}
                    {cities.length === 0 && (
                        <TableRow>
                            <TableCell colSpan={8} align="center">
                                Нет данных
                            </TableCell>
                        </TableRow>
                    )}
                </TableBody>
            </Table>

            <TablePagination
                component="div"
                count={totalElements}
                page={page}
                onPageChange={handleChangePage}
                rowsPerPage={size}
                onRowsPerPageChange={handleChangeRowsPerPage}
                rowsPerPageOptions={[5, 10, 20, 50]}
                labelRowsPerPage="Строк на странице"
            />
        </>
    );
}
