import React from 'react';
import { Typography, Stack, TextField, Button } from '@mui/material';

export default function CitiesFilters({ filters, onChange, onApply }) {
    const handleFieldChange = (field) => (event) => {
        onChange({
            ...filters,
            [field]: event.target.value,
        });
    };

    return (
        <>
            <Typography variant="subtitle1" gutterBottom>
                Фильтры
            </Typography>
            <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2} mb={2}>
                <TextField
                    label="Имя содержит"
                    value={filters.name}
                    onChange={handleFieldChange('name')}
                    size="small"
                />
                <TextField
                    label="Население от"
                    value={filters.popMin}
                    onChange={handleFieldChange('popMin')}
                    size="small"
                    type="number"
                />
                <TextField
                    label="Население до"
                    value={filters.popMax}
                    onChange={handleFieldChange('popMax')}
                    size="small"
                    type="number"
                />
                <Button variant="contained" onClick={onApply}>
                    Применить
                </Button>
            </Stack>
        </>
    );
}
