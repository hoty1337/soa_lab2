import React from 'react';
import {Alert} from "@mui/material";

export default function OperationResult({ result }) {
    if (!result) return null;

    if (result.type === 'success') {
        return (
            <Alert severity="success" sx={{ mt: 2 }}>
                Успешно!
            </Alert>
        );
    }

    return null;
}
