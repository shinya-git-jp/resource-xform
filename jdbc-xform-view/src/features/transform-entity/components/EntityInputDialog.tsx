import Box from '@mui/material/Box';
import { Button, Dialog, IconButton, InputLabel, MenuItem, Select, TextField, Toolbar, Typography } from '@mui/material';
import EntityForm from '../../entity/components/EntityForm';
import { TitleTreeItem } from '../../../utils/utils';
import { SimpleTreeView } from '@mui/x-tree-view/SimpleTreeView';
import { Close } from '@mui/icons-material';
import { useEntityInputDialogData } from '../hooks/useEntityInputDialogData';

interface InputDialogProps {
    open: boolean;
    initialScript: EntityInput;
    onSubmit: (script: EntityInput) => void;
    onClose: () => void;
}
const EntityInputDialog: React.FC<InputDialogProps> = ({open, initialScript, onSubmit, onClose}) => {
    const {script,
        setScript,
        entities,
        settings
    } = useEntityInputDialogData(initialScript);
    
    return (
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
                新しいアイテムを追加する
                </Typography>
            </Toolbar>
        </Box>
        <Box padding="30px" component={"form"} onSubmit={async (e)=> {
            e.preventDefault();
            onSubmit({
                id: script.id,
                description: script.description,
                entity: script.entity,
                setting: script.setting,
            });
            onClose();
        }}>
            
            <Box textAlign="right" marginBottom={2}>
                <Button variant="outlined" type="submit" sx={{marginTop: 3}}>保存</Button>
            </Box>
            <Box textAlign="left" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginTop: 3}}>
              
                <Typography fontWeight={"bold"}>条件情報</Typography>
            
                <Box marginTop="10px" textAlign="start">
                    <InputLabel required>デスクリプション: </InputLabel>
                    <TextField
                    required
                    size="small"
                    id="outlined-required"
                    name="description"
                    value={script.description}
                    placeholder='Description'
                    fullWidth={true}
                    onChange={(e) => {setScript({... script, description: e.target.value})}}
                    />
                </Box>
                <Box marginTop="10px" textAlign="start">
                    <InputLabel required>エンティティ名: </InputLabel>
                    <Select
                        required
                        size="small"
                        displayEmpty
                        data-testid={"selected-entity"}
                        value={script.entity ? JSON.stringify(script.entity) : ""}
                        fullWidth={true}
                        onChange={(e) => {
                            let tempEntity = e.target.value;
                            if (e.target.value == "") {
                                tempEntity = null;
                            }
                            const entity: Entity = JSON.parse(tempEntity);
                            setScript({...script, entity: entity});
                        }}
                        >
                        <MenuItem disabled value="">
                        <em>エンティティを選んでください</em>
                        </MenuItem>
                        {entities.map((item: any) => (
                        <MenuItem key={item.id} value={JSON.stringify(item)}>
                            {item.savedName}
                        </MenuItem>
                        ))}
                    </Select>
                </Box>
                <EntityForm initialEntity={script.entity ? script.entity : {
                    id: "",
                    savedName: "",
                    name: "",
                    phyName: "",
                    databaseName: "",
                    columns: [],
                    uniqueKeys: [],
                    foreignKeys: [],
                    savedTime: new Date().toISOString()
                }} onSubmit={()=>{}} isForm={false}/>
            </Box>
            <SimpleTreeView defaultExpandedItems={['grid']} >
                <TitleTreeItem itemId="grid" label="追加情報">
                
                <Box textAlign="left" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginTop: 3}}>
                    <SimpleTreeView>
                        <TitleTreeItem itemId="setting" label="設定情報">
                            <Box marginTop="10px" textAlign="start">
                                <InputLabel>設定:</InputLabel>
                                <Select
                                    size="small"
                                    displayEmpty
                                    data-testid="selected-setting"
                                    value={JSON.stringify(script.setting)}
                                    fullWidth={true}
                                    onChange={(e) => {
                                        let tempSetting = e.target.value;
                                        if (e.target.value == "") {
                                            tempSetting = ""
                                        }
                                        const setting: Setting = JSON.parse(tempSetting);
                                        setScript({...script, setting: setting})
                                    }}
                                >
                                    <MenuItem  value="">
                                        <em>設定を選んでください</em>
                                    </MenuItem>
                                    {settings.map((item: any) => (
                                    <MenuItem key={item.id} value={JSON.stringify(item)}>
                                        {item.savedName}
                                    </MenuItem>
                                    ))}
                                </Select>
                            </Box>
                        </TitleTreeItem>
                      </SimpleTreeView>
                    </Box>
                </TitleTreeItem>
            </SimpleTreeView>
        </Box>
        </Dialog>
        
    );
}

export default EntityInputDialog;