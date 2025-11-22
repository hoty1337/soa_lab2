import React, { useState } from 'react';
import { Typography, Stack, TextField, Button } from '@mui/material';

export default function KillForm({ onSubmit, loading }) {
    const [killId, setKillId] = useState('');

    const handleClick = () => {
        if (!killId) return;
        onSubmit(killId);
    };

    return (
        <>
            <Typography variant="subtitle1" gutterBottom>
                Kill
            </Typography>
            <Stack direction={{ xs: 'column', sm: 'row' }} spacing={2} mb={2}>
                <TextField
                    label="ID города"
                    type="number"
                    value={killId}
                    onChange={(e) => setKillId(e.target.value)}
                />
                <Button
                    variant="contained"
                    onClick={handleClick}
                    disabled={loading}
                >
                    Убить всех
                </Button>
            </Stack>
        </>
    );
}
