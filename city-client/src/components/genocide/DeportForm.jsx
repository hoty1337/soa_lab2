import React, { useState } from 'react';
import { Typography, Stack, TextField, Button } from '@mui/material';

export default function DeportForm({ onSubmit, loading }) {
    const [fromId, setFromId] = useState('');
    const [toId, setToId] = useState('');

    const handleClick = () => {
        if (!fromId || !toId) return;
        onSubmit(fromId, toId);
    };

    return (
        <>
            <Typography variant="subtitle1" gutterBottom>
                Deport
            </Typography>
            <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2} mb={2}>
                <TextField
                    label="Из города (fromId)"
                    type="number"
                    value={fromId}
                    onChange={(e) => setFromId(e.target.value)}
                />
                <TextField
                    label="В город (toId)"
                    type="number"
                    value={toId}
                    onChange={(e) => setToId(e.target.value)}
                />
                <Button
                    variant="contained"
                    onClick={handleClick}
                    disabled={loading}
                >
                    Депортировать
                </Button>
            </Stack>
        </>
    );
}
