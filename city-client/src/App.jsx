import React, { useState } from 'react';
import {
    AppBar,
    Toolbar,
    Typography,
    Tabs,
    Tab,
    Container,
    CssBaseline,
} from '@mui/material';
import { ThemeProvider, createTheme } from '@mui/material/styles';
import CitiesPage from './components/cities/CitiesPage';
import GenocidePage from './components/genocide/GenocidePage';

const theme = createTheme();

function App() {
    const [tab, setTab] = useState(0);

    return (
        <ThemeProvider theme={theme}>
            <CssBaseline />
            <AppBar position="static">
                <Toolbar>
                    <Typography variant="h6">
                        SOA Lab 2 - Client App
                    </Typography>
                </Toolbar>
                <Tabs
                    value={tab}
                    onChange={(_, v) => setTab(v)}
                    indicatorColor="secondary"
                    textColor="inherit"
                    variant="fullWidth"
                >
                    <Tab label="Города" />
                    <Tab label="Genocide" />
                </Tabs>
            </AppBar>

            <Container sx={{ mt: 4, mb: 4 }}>
                {tab === 0 && <CitiesPage />}
                {tab === 1 && <GenocidePage />}
            </Container>
        </ThemeProvider>
    );
}

export default App;
