import * as React from 'react';
import Box from '@mui/material/Box';
import { Dialog, IconButton, Toolbar, Typography } from '@mui/material';
import { Close } from '@mui/icons-material';
import EntityForm from './EntityForm';

interface EntityDialogProps {
    open: boolean;
    initialEntity: Entity;
    onSubmit: (entity: Entity) => void;
    onClose: () => void;
}

export const EntityDialog: React.FC<EntityDialogProps> = ({open, initialEntity, onSubmit, onClose}) => {
    return (
        <div>
            <Dialog
            fullScreen
            open={open}
            onClose={onClose}
            >
                <Box sx={{ position: 'relative', backgroundColor: "white", color: "#1b85d1", borderBottom: "solid", borderBottomWidth: "0.5px", borderBottomColor: "black"}}>
                <Toolbar>
                    <IconButton
                        edge="start"
                        color="inherit"
                        onClick={onClose}
                        aria-label="close"
                    >
                        <Close />
                    </IconButton>
                    <Typography sx={{ ml: 2, flex: 1 }} variant="h6" fontWeight="bold" component="div">
                        エンティティ
                    </Typography>
                </Toolbar>
                </Box>
                <EntityForm
                    initialEntity={initialEntity}
                    onSubmit={onSubmit}
                    onClose={onClose}
                />
            </Dialog>
        </div>
        
  );
}

export default EntityDialog;