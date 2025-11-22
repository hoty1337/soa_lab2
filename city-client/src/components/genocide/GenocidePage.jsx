import React, { useState } from 'react';
import { Box, Paper, Typography, Alert } from '@mui/material';
import KillForm from './KillForm';
import DeportForm from './DeportForm';
import OperationResult from './OperationResult';
import { killCity, deportPopulation } from '../../api/genocideApi';

export default function GenocidePage() {
    const [result, setResult] = useState(null);
    const [error, setError] = useState(null);
    const [loadingKill, setLoadingKill] = useState(false);
    const [loadingDeport, setLoadingDeport] = useState(false);

    const handleKill = async (id) => {
        setError(null);
        setResult(null);
        setLoadingKill(true);

        try {
            await killCity(Number(id));
            setResult({ type: 'success' });
        } catch (e) {
            console.error(e);
            setError(extractError(e));
        } finally {
            setLoadingKill(false);
        }
    };

    const handleDeport = async (fromId, toId) => {
        setError(null);
        setResult(null);
        setLoadingDeport(true);
        try {
            await deportPopulation(Number(fromId), Number(toId));
            setResult({ type: 'success' });
        } catch (e) {
            console.error(e);
            setError(extractError(e));
        } finally {
            setLoadingDeport(false);
        }
    };

    function extractError(e, fallback = 'Неизвестная ошибка') {
        const data = e.response?.data;
        if (data) {
            if (typeof data === 'string') return data;
            if (data.message) return data.message;
            if (data.error) return data.error;
        }

        if (typeof e.message === 'string') {
            const jsonStart = e.message.indexOf('{');
            if (jsonStart !== -1) {
                const jsonPart = e.message.slice(jsonStart);
                try {
                    const parsed = JSON.parse(jsonPart);
                    if (parsed.message) return parsed.message;
                    if (parsed.error) return parsed.error;
                } catch {}
            }
            return e.message;
        }

        return fallback;
    }

    return (
        <Box>
            <Typography variant="h5" gutterBottom>
                Genocide Service
            </Typography>

            <Paper sx={{ p: 2, mb: 2 }}>
                <KillForm onSubmit={handleKill} loading={loadingKill} />
                <DeportForm onSubmit={handleDeport} loading={loadingDeport} />

                {error && (
                    <Alert severity="error" sx={{ mt: 2 }}>
                        {error}
                    </Alert>
                )}

                <OperationResult result={result} />
            </Paper>
        </Box>
    );
}
