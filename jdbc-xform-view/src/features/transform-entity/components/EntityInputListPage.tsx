import * as React from 'react';
import Box from '@mui/material/Box';
import { Menu, Button, Checkbox, Dialog, Grid2, IconButton, InputLabel, List, ListItem, ListItemButton, ListItemText, MenuItem, Select, TextField, Toolbar, Typography } from '@mui/material';
import ConfirmationPage from './EntityTransformDialog';
import { Close } from '@mui/icons-material';
import { SimpleTreeView } from '@mui/x-tree-view/SimpleTreeView';
import { v4 as uuidv4 } from 'uuid';
import EntityInputDialog from './EntityInputDialog';
import { CustomTreeItem, TitleTreeItem } from '../../../utils/utils';
import { useEntityInputListPageData } from '../hooks/useEntityInputListPageData';
import KeyboardArrowDownIcon from '@mui/icons-material/KeyboardArrowDown';
import Tab from '@mui/material/Tab';
import TabContext from '@mui/lab/TabContext';
import TabList from '@mui/lab/TabList';
import TabPanel from '@mui/lab/TabPanel';

const EntityInputListPage: React.FC = () => {
  const {
    open,
    setOpen,
    openPreview,
    setOpenPreview,
    settings,
    setGlobalSetting,
    tempGlobalSetting,
    setTempGlobalSetting,
    scripts,
    setScript,
    removeScript,
    scriptsChecked,
    setScriptsChecked,
    script,
    addScript,
    searchTerm,
    setSearchTerm
  } = useEntityInputListPageData();
  const onChangeGlobalSetting = (event: React.ChangeEvent<HTMLInputElement>) => {
    let setting = event.target.value;
    if (event.target.value == "") {
      setting = null;
    }
    const tempSetting = settings.find((item: Setting) => item.id == setting);
    setGlobalSetting(tempSetting);
    setTempGlobalSetting(tempSetting);
  }
  const handleClickOpen = () => {
    setOpen(true);
  };
  const handleClose = () => {
    setOpen(false);
  };
  const handleClickOpenPreview = async () => {
    if (scripts.length == 0) { 
      alert("エンティティを追加してください。")
      return;
    }
    if (tempGlobalSetting == undefined || tempGlobalSetting == null) {
      alert("設定を選んでください。")
      return;
    }
    setOpenPreview(true);
  };
  const handleClickClosePreview = () => {
    setOpenPreview(false);
  };
  const openScriptDetails = (id: string) => {
    const script = scripts.find((script) => script.id == id);
    if (script) {
      setScript(script);
      handleClickOpen();
    }
  }
  const addNewScript = () => {
    setScript({
      id: uuidv4(), 
      description: "",
      entity: null,
      setting: null
    });
    handleClickOpen();
  }
  const isSelectedScriptExist = () : boolean => {
    return Object.values(scriptsChecked).every(element => !element);
  }
  const deleteSubjectScripts = () => {
    const userConfirmed = window.confirm("Are you sure you want to delete?");
    if (userConfirmed) {
      Object.keys(scriptsChecked).forEach((key)=> {
        if (scriptsChecked[key]) {
          removeScript(key);
        }
      })
      setScriptsChecked([])
    }
  }
  const filteredEntities = scripts.filter((entity) => {
      const searchValue = searchTerm.toLowerCase();
      const isIncluded = entity.description.toLowerCase().includes(searchValue);
      if (!isIncluded) {
        scripts[entity.id] = false;
      }
      return isIncluded;
    }
  );
  const addItem = (script: EntityInput) => {
      const tempScript = scripts.find(s=> script.id == s.id);
      if (tempScript) {
          tempScript.description = script.description;
          tempScript.entity = script.entity;
          tempScript.setting = script.setting;
      } else {
          addScript({
              id: script.id,
              description: script.description,
              entity: script.entity,
              setting: script.setting,
          });
      }
      alert("保存しました。");
      resetScript();
  }
  const resetScript = () => {
    setScript({
      id: "0",
      description: "",
      entity: null,
      setting: null
    });
  }

  const [anchorElMenu, setAnchorElMenu] = React.useState<null | HTMLElement>(null);
  const menuOpen = Boolean(anchorElMenu);
  const handleClickMenu = (event: React.MouseEvent<HTMLElement>) => {
    setAnchorElMenu(event.currentTarget);
  };
  const handleCloseMenu = () => {
    setAnchorElMenu(null);
  };
  const [tabIndex, setTabIndex] = React.useState('1');
  const handleTabChange = (event: React.SyntheticEvent, newValue: string) => {
    setTabIndex(newValue);
  };

  return (
      <Box textAlign="center" paddingBottom="50px" >
        <Box display="flex">
          <Box sx={{marginBottom: "10px", textAlign: "left"}}>
            <Typography variant="h6" textTransform="uppercase" fontWeight="bold" >GEF-JDBCのAPIコード変換ページ</Typography>
            <Typography gutterBottom textAlign={"left"} fontSize={16} sx={{color: "#999797"}}>
                生SQLクエリからGEF-JDBCのAPIコードに変換するためのページです。
            </Typography>
          </Box>
          <Box flexGrow={1} textAlign={"right"} alignContent={"right"} paddingRight={"25px"}>
            <Button variant='outlined' onClick={handleClickOpenPreview}>変換の実行</Button>
          </Box>
        </Box>
      
        <Box display="flex" flexDirection="column" margin="auto">
          <TabContext value={tabIndex}>
            <Box sx={{ borderBottom: 1, borderColor: 'divider' }}>
              <TabList onChange={handleTabChange} aria-label="lab API tabs example">
                <Tab label="変換設定の選択" value="1" />
                <Tab label="変換条件の管理" value="2" />
              </TabList>
            </Box>
            <TabPanel value="1">
              <Typography fontWeight={"bold"} textAlign={"left"}>
                変換設定の選択タブ
              </Typography>
              <Typography textAlign={"left"} fontSize={16} sx={{color: "#999797"}}marginBottom={2}>
                このタブは「変換設定管理」ページに登録された「変換設定」を選択してください。選択された変換設定は変換を実行する時に使用されます。
              </Typography>
              <Box textAlign="left" paddingTop="10px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5, marginBottom: 2}}>
                  <Box>
                    <InputLabel required>設定: </InputLabel>
                    <Select
                      required
                      size="small"
                      displayEmpty
                      value={tempGlobalSetting ? tempGlobalSetting.id : ""}
                      onChange={onChangeGlobalSetting}
                      fullWidth={true}
                    >
                      <MenuItem disabled value="">
                        <em>設定を選んでください</em>
                      </MenuItem>
                      {settings.map((item: Setting) => (
                        <MenuItem key={item.id} value={item.id}>
                          {item.savedName}
                        </MenuItem>
                      ))}
                    </Select>
                  <Box>
                    <SimpleTreeView defaultExpandedItems={['grid']}>
                      <CustomTreeItem itemId="grid" label="詳細">
                        
                        <Box display={"flex"}>
                          <Typography fontWeight="bold" sx={{fontSize: "10pt"}}>Transform：</Typography>
                        </Box>
                        <Box paddingLeft="20px">
                          <Box display={"flex"}>
                            <Typography fontWeight="bold" sx={{fontSize: "10pt"}}>エンコーディング：</Typography>
                            <Typography fontSize={"10pt"}>{tempGlobalSetting ? tempGlobalSetting.transform.encoding : "None"}</Typography>
                          </Box>
                          <Box display={"flex"}>
                            <Typography fontWeight="bold" sx={{fontSize: "10pt"}}>クエリモード：</Typography>
                            <Typography fontSize={"10pt"}>{tempGlobalSetting ? tempGlobalSetting.transform.entityQuery : true}</Typography>
                          </Box>
                          <Box display={"flex"}>
                            <Typography fontWeight="bold" sx={{fontSize: "10pt"}}>エイリアスコラム名を使用する：</Typography>
                            <Typography fontSize={"10pt"}>{tempGlobalSetting ? tempGlobalSetting.transform.forceAliasColumn ? "true" : "false" : "None"}</Typography>
                          </Box>
                          <Box display={"flex"}>
                            <Typography fontWeight="bold" sx={{fontSize: "10pt"}}>外部キーを使用する：</Typography>
                            <Typography fontSize={"10pt"}>{tempGlobalSetting ? tempGlobalSetting.transform.useForeignKey ? "true" : "false": "None"}</Typography>
                          </Box>
                          <Box display={"flex"}>
                            <Typography fontWeight="bold" sx={{fontSize: "10pt"}}>expMapを使用する：</Typography>
                            <Typography fontSize={"10pt"}>{tempGlobalSetting ? tempGlobalSetting.transform.useExpMap ? "true" : "false" : "None"}</Typography>
                          </Box>
                        </Box>
                      
                      </CustomTreeItem>
                    </SimpleTreeView>
                  </Box>
                  </Box>
              </Box>
            </TabPanel>
            <TabPanel value="2">
              <Box display={"flex"} flexGrow={1}>
                <Box>
                  <Typography fontWeight={"bold"} textAlign={"left"}>
                    変換条件の管理タブ
                  </Typography>
                  <Typography textAlign={"left"} fontSize={16} sx={{color: "#999797"}}marginBottom={2}>
                    このタブは変換するための条件を管理します。変換条件の中に仮想表IDや他の条件などを設定することができます。
                  </Typography>
                </Box>
                <Box textAlign="right" flexGrow={1} paddingBottom="10px" >
                  <Button variant='outlined' onClick={addNewScript}>変換条件の新規作成</Button>
                </Box>
              </Box>
              <Box textAlign="left" paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 1, borderRadius: 5, marginBottom: 2}}>
                <Box display="flex">
                  <Typography variant="h6" fontWeight={"bold"} textAlign={"left"} marginBottom={1}>仮想表転換の条件一覧</Typography>
                  <Box alignContent="right" flexGrow={1} justifyContent={"flex-end"} textAlign="right" marginBottom={2}><Button variant="outlined" onClick={handleClickMenu} endIcon={<KeyboardArrowDownIcon />}>アクション</Button></Box>
                    <Menu
                      id="demo-positioned-menu"
                      aria-labelledby="demo-positioned-button"
                      anchorEl={anchorElMenu}
                      open={menuOpen}
                      onClose={handleCloseMenu}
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
                        deleteSubjectScripts();
                        handleCloseMenu();
                      }} disabled={isSelectedScriptExist()}>削除</MenuItem>
                    </Menu>
                  </Box>
                <Grid2 container spacing={2}>
                 <TextField fullWidth label="検索" id="inputSearchField" size="small" value={searchTerm} onChange={e=> {
                    setSearchTerm(e.target.value)}
                  }/>
                </Grid2>
                {filteredEntities.length == 0 ? (
                  <Box textAlign="center" fontSize="15pt" data-testid="empty-input-image"> 
                      <img src="/empty-box.png" width="200px"></img>
                      <Typography variant='h6' fontWeight="bold">変換条件は空です</Typography>
                  </Box>
                ) : 
                <>
                  <List sx={{ width: '100%', bgcolor: 'background.paper' }}>
                    {filteredEntities.map((item: any, index: number) => (
                        <ListItem
                          key={item.description}
                          disablePadding
                        >
                          <Checkbox
                            edge="start"
                            checked={scriptsChecked[index]}
                            tabIndex={-1}
                            data-testid={"script-checkbox-"+index}
                            disableRipple
                            onChange={(e)=> {
                              scriptsChecked[item.id] = e.target.checked;
                              setScriptsChecked({...scriptsChecked})
                            }}
                            inputProps={{ 'aria-labelledby': item.id }}
                          />
                          <ListItemButton data-testid={"script-item-"+index} role={undefined} onClick={()=>openScriptDetails(item.id)} dense>
                            <ListItemText primary={<React.Fragment>
                              <Typography fontWeight="bold" fontSize={"14px"}>{item.description}</Typography>
                            </React.Fragment>} secondary={item.entity.savedName} />
                          </ListItemButton>
                        </ListItem>
                      ))}
                    
                    </List>
                </>
                }
            </Box>
            </TabPanel>
          </TabContext>
        </Box>
      <EntityInputDialog
        open={open}
        onClose={handleClose}
        onSubmit={(script) => {
          addItem(script);
          handleClose();
        }}
        initialScript={script}
      />

      <Dialog
        fullScreen
        open={openPreview}
        onClose={handleClickClosePreview}
      >
        <Box sx={{ position: 'relative', backgroundColor: "white", color: "#1b85d1", borderBottom: "solid", borderBottomWidth: "0.5px", borderBottomColor: "black"}}>
          <Toolbar>
              <IconButton
                edge="start"
                color="inherit"
                onClick={handleClickClosePreview}
                aria-label="close"
              >
                <Close />
              </IconButton>
              <Typography sx={{ ml: 2, flex: 1 }} variant="h6" fontWeight="bold" component="div">
              処理画面
              </Typography>
          </Toolbar>
        </Box>
        <ConfirmationPage/>
      </Dialog>
      <div id="loadingOverlay2" className="overlay">
          <div style={{display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', height: '100%'}}>
              <div className="spinner"></div>
              <div style={{ paddingLeft: '20px', paddingTop: '20px' }}>確認中...</div>
          </div>
      </div>
    </Box>
  );
}

export default EntityInputListPage;