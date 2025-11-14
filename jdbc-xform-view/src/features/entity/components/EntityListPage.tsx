import * as React from 'react';
import Box from '@mui/material/Box';
import { Button, Checkbox, List, ListItem, ListItemButton, ListItemText, TextField, Typography, Menu, MenuItem, } from '@mui/material';
import EntityPage from './EntityDialog';
import { EntitiesSchema, exportFile, readYaml, saveEntitiesToBrowser } from '../../../utils/utils';
import { v4 as uuidv4 } from 'uuid';
import { useEntityListPageData } from '../hooks/useEntityListPageData';
import KeyboardArrowDownIcon from '@mui/icons-material/KeyboardArrowDown';

export const EntityListPage : React.FC = () => {
  const { 
    openDialog,
    setOpenDialog,
    entities,
    setEntities,
    setEntity,
    entitiesChecked,
    setEntitiesChecked,
    removeEntity,
    fileInputRef,
    searchTerm,
    setSearchTerm,
    entity,
    addEntity,
    resetEntity
  } = useEntityListPageData();
  const handleClickOpenDialog = () => {
    setOpenDialog(true);
  };
  const handleClickCloseDialog = () => {
    setOpenDialog(false);
  }
  const openEntityDetail = (id: string) => {
    const entity = entities.find((entity: Entity) => entity.id == id);
    if (entity) {
      setEntity({
        id: entity.id,
        savedName: entity.savedName,
        name: entity.name,
        phyName: entity.phyName,
        databaseName: entity.databaseName,
        columns: entity.columns,
        uniqueKeys: entity.uniqueKeys,
        foreignKeys: entity.foreignKeys,
        savedTime: entity.savedTime
      });
    }
    handleClickOpenDialog();
  }
  const addNewEntity = () => {
    setEntity({
      id: uuidv4(),
      savedName: "",
      name: "",
      phyName: "",
      databaseName: "",
      columns: [],
      uniqueKeys: [],
      foreignKeys: [],
      savedTime: new Date().toLocaleString(),
    });
    handleClickOpenDialog();
  }
  const exportEntities = () => {
    let userInput = prompt("ファイル名を入力してください(拡張子を含まない):（デフォルト：entities）");

    if (userInput !== null && userInput.trim() !== "") {
        userInput = userInput.trim();
    } else {
        userInput = "entities";
    }

    exportFile(getCheckedEntities(), userInput);
  }
  const handleImportFile = () => {
    fileInputRef.current.click();
  };
  const parsedData = (data: Array<Entity>) => {
    try {
      EntitiesSchema.parse(data);
      setEntities(data);
      saveEntitiesToBrowser(data);
    } catch(e) {
      console.error("Invalid data format:", e);
      alert("フォーマットは違います。")
    }
    
  }
  const importEntities = (event: React.ChangeEvent<HTMLInputElement>) => {
    const file = event.target.files[0];
    if (file) {
      readYaml(file, parsedData);
    }
  };
  const isSelectedEntitiesExist = () : boolean => {
    return Object.values(entitiesChecked).every(element => !element);
  }
  const deleteSubjectEntities = () => {
    const userConfirmed = window.confirm("Are you sure you want to delete?");
    if (userConfirmed) {
      getCheckedEntities().forEach((entity)=> {
        console.log(entity.id);
        if (entitiesChecked[entity.id]) {
          removeEntity(entity.id);
        }
      })
      setEntitiesChecked([])
    }
  }
  const filteredEntities = entities.filter((entity: Entity) => {
      const searchValue = searchTerm.toLowerCase();
      const isIncluded = entity.savedName.toLowerCase().includes(searchValue);
      if (!isIncluded) {
        entitiesChecked[entity.id] = false;
      }
      return isIncluded;
    }
  );
  const getCheckedEntities = ()=> {
    const checkedEntities = entities.filter((entity: Entity) => entitiesChecked[entity.id]);
    return checkedEntities;
  }
  const registerEntity = (entity: Entity) => {
    if (entity.columns.length == 0) {
        alert("カラムを追加してください。");
        return;
    }
    for (const uk of entity.uniqueKeys) {
        if (uk.columns.length == 0) {
            alert("ユニークキーのカラムを追加してください。");
            return;
        }
    }
    for (const fk of entity.foreignKeys) {
        if (fk.columns.length == 0) {
            alert("外部キーを追加してください。");
            return;
        }
    }
    const tempEntity = entities.find((s: {id: string}) => s.id === entity.id);
    if (tempEntity) {
        tempEntity.savedName = entity.savedName;
        tempEntity.name = entity.name;
        tempEntity.phyName = entity.phyName;
        tempEntity.databaseName = entity.databaseName;
        tempEntity.columns = entity.columns;
        tempEntity.uniqueKeys = entity.uniqueKeys;
        tempEntity.foreignKeys = entity.foreignKeys;
        tempEntity.savedTime = new Date().toLocaleString();
    } else {
        addEntity({
            id: entity.id,
            savedName: entity.savedName,
            name: entity.name,
            phyName: entity.phyName,
            databaseName: entity.databaseName,
            columns: entity.columns,
            uniqueKeys: entity.uniqueKeys,
            foreignKeys: entity.foreignKeys,
            savedTime: new Date().toLocaleString(),
        })
    }
    saveEntitiesToBrowser(entities);
    resetEntity();
    alert("保存しました。");
    handleClickCloseDialog();
  }

  
  const [anchorEl, setAnchorEl] = React.useState<null | HTMLElement>(null);
  const open = Boolean(anchorEl);
  const handleClick = (event: React.MouseEvent<HTMLElement>) => {
    setAnchorEl(event.currentTarget);
  };
  const handleClose = () => {
    setAnchorEl(null);
  };
  return (
    <Box>
        <Box sx={{marginBottom: "5px"}}>
          <Box display="flex">
            <Box sx={{marginBottom: "10px", textAlign: "left"}}>
              <Typography variant="h6" textTransform="uppercase" fontWeight="bold" >エンティティメタ情報の管理ページ</Typography>
              <Typography gutterBottom textAlign={"left"} fontSize={16} sx={{color: "#999797"}}>
                変換を実行するためのエンティティメタ情報を管理するためのページです。
              </Typography>
            </Box>
              <Box flexGrow={1} textAlign={"right"}>
                <Box textAlign="right" marginBottom={2}><Button variant="outlined"  onClick={addNewEntity}>メタ情報の新規作成</Button></Box>
              </Box>
          </Box>
        </Box>
        <input
          ref={fileInputRef}
          type="file"
          test-id="fileInputEntityList"
          accept=".yaml, .yml" 
          style={{ display: 'none' }} 
          onChange={importEntities}
        />
        <Box textAlign="center" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 1, borderRadius: 5}}>
            <Box display="flex">
              <Typography variant='h6' fontWeight={"bold"} textAlign={"left"} marginBottom={1}>エンティティメタ情報の一覧</Typography>
              <Box alignContent="right" flexGrow={1} justifyContent={"flex-end"} textAlign="right" marginBottom={2}><Button variant="outlined" onClick={handleClick} endIcon={<KeyboardArrowDownIcon />}>アクション</Button></Box>
              <Menu
                id="demo-positioned-menu"
                aria-labelledby="demo-positioned-button"
                anchorEl={anchorEl}
                open={open}
                onClose={handleClose}
                anchorOrigin={{
                  vertical: 'top',
                  horizontal: 'left',
                }}
                transformOrigin={{
                  vertical: 'top',
                  horizontal: 'left',
                }}
              >
                <MenuItem onClick={()=> {
                  handleImportFile();
                  handleClose();
                }}>
                インポート</MenuItem>
                <MenuItem onClick={()=> {
                  exportEntities();
                  handleClose();
                }} disabled={isSelectedEntitiesExist()}>エクスポート</MenuItem>
                <MenuItem onClick={()=> {
                  deleteSubjectEntities();
                  handleClose();
                }} disabled={isSelectedEntitiesExist()}>削除</MenuItem>
              </Menu>
            </Box>
           <TextField fullWidth label="保存名で検索する" id="settingSearchField" size="small" value={searchTerm} onChange={e=> {
              setSearchTerm(e.target.value)}
            }/>
            {filteredEntities.length == 0 ? (
                    <Box textAlign="center" fontSize="15pt" data-testid="empty-setting-image"> 
                        <img src="/empty-box.png" width="200px"></img>
                        <Typography variant='h6' fontWeight="bold">アイテムは空です</Typography>
                    </Box>
              ) : 
            <List sx={{ width: '100%', bgcolor: 'background.paper' }}>
                {filteredEntities.map((entity, index) => {
                    return (
                      <ListItem
                        key={entity.id}
                        disablePadding
                      >
                         <Checkbox
                          edge="start"
                          data-testid={"entity-checkbox-"+index}
                          checked={entitiesChecked[index]}
                          tabIndex={-1}
                          disableRipple
                          onChange={(e)=> {
                            entitiesChecked[entity.id] = e.target.checked;
                            setEntitiesChecked({...entitiesChecked});
                          }}
                          inputProps={{ 'aria-labelledby': entity.id }}
                        />
                        
                        <ListItemButton data-testid={"entity-item-"+index} role={undefined} onClick={()=>openEntityDetail(entity.id)} dense>
                          <ListItemText 
                            primary={<React.Fragment>
                              <Typography fontWeight="bold" fontSize={"14px"}>{entity.savedName}</Typography>
                            </React.Fragment>} secondary={entity.savedTime} />
                        </ListItemButton>
                      </ListItem>
                    );
                })}
                </List>
            }
        </Box>
        <EntityPage open={openDialog} initialEntity={entity} onSubmit={registerEntity} onClose={handleClickCloseDialog}/>
    </Box>
  );
}

export default EntityListPage;