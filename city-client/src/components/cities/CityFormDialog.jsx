import React from 'react';
import {
    Dialog,
    DialogTitle,
    DialogContent,
    DialogActions,
    TextField,
    Stack,
    Button,
    MenuItem,
} from '@mui/material';

export const GOVERNMENTS = [
    'IDEOCRACY',
    'KRITARCHY',
    'OLIGARCHY'
];

export const GOVERNMENTS_FILTER = [
    'IDEOCRACY',
    'KRITARCHY',
    'OLIGARCHY',
    ''
];

export const emptyCityForm = {
    id: null,
    name: '',
    x: '',
    y: '',
    area: '',
    population: '',
    metersAboveSeaLevel: '',
    telephoneCode: '',
    agglomeration: '',
    government: '',
    governorName: '',
};

export default function CityFormDialog({
   open,
   form,
   onChange,
   onClose,
   onSubmit,
}) {
    const handleFieldChange = (field) => (event) => {
        onChange({
            ...form,
            [field]: event.target.value,
        });
    };

    const handleSubmit = () => {
        onSubmit(form);
    };

    return (
        <Dialog open={open} onClose={onClose} maxWidth="sm" fullWidth>
            <DialogTitle>
                {form.id == null ? 'Создать город' : `Редактировать город #${form.id}`}
            </DialogTitle>
            <DialogContent sx={{ pt: 2 }}>
                <Stack spacing={2}>
                    <TextField
                        label="Название"
                        value={form.name}
                        onChange={handleFieldChange('name')}
                        fullWidth
                        required
                    />
                    <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2}>
                        <TextField
                            label="Координата X"
                            value={form.x}
                            onChange={handleFieldChange('x')}
                            type="number"
                            fullWidth
                            required
                        />
                        <TextField
                            label="Координата Y"
                            value={form.y}
                            onChange={handleFieldChange('y')}
                            type="number"
                            fullWidth
                            required
                        />
                    </Stack>
                    <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2}>
                        <TextField
                            label="Площадь"
                            value={form.area}
                            onChange={handleFieldChange('area')}
                            type="number"
                            fullWidth
                            required
                        />
                        <TextField
                            label="Население"
                            value={form.population}
                            onChange={handleFieldChange('population')}
                            type="number"
                            fullWidth
                            required
                        />
                    </Stack>
                    <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2}>
                        <TextField
                            label="Высота над ур. моря"
                            value={form.metersAboveSeaLevel}
                            onChange={handleFieldChange('metersAboveSeaLevel')}
                            type="number"
                            fullWidth
                        />
                        <TextField
                            label="Телефонный код"
                            value={form.telephoneCode}
                            onChange={handleFieldChange('telephoneCode')}
                            type="number"
                            fullWidth
                            required
                        />
                    </Stack>
                    <TextField
                        label="Агломерация"
                        value={form.agglomeration}
                        onChange={handleFieldChange('agglomeration')}
                        type="number"
                        fullWidth
                    />
                    <TextField
                        label="Форма правления"
                        select
                        value={form.government}
                        onChange={handleFieldChange('government')}
                        fullWidth
                        required
                    >
                        {GOVERNMENTS.map((g) => (
                            <MenuItem key={g} value={g}>
                                {g}
                            </MenuItem>
                        ))}
                    </TextField>
                    <TextField
                        label="Имя губернатора"
                        value={form.governorName}
                        onChange={handleFieldChange('governorName')}
                        fullWidth
                        required
                    />
                </Stack>
            </DialogContent>
            <DialogActions>
                <Button onClick={onClose}>Отмена</Button>
                <Button onClick={handleSubmit} variant="contained">
                    Сохранить
                </Button>
            </DialogActions>
        </Dialog>
    );
}
