import * as React from 'react';
import '../../../styles/report.css';
import Box from '@mui/material/Box';
import { Button, Checkbox, Dialog, DialogActions, DialogContent, DialogTitle, FormControlLabel, IconButton, InputLabel, MenuItem, Select, Skeleton, TextField, Tooltip, Typography } from '@mui/material';
import { Close } from '@mui/icons-material';
import InfoIcon from '@mui/icons-material/Info';
import { useCodeTransformDialogData } from '../hooks/useCodeTransformDialogData';

const fadeInOutStyles = {
    animation: 'fadeInOut 2s infinite',
};
export const CodeTransformDialog: React.FC = () => {
    const {
        transformEncoding,
        setTransformEncoding,
        forceAliasColumn,
        setForceAliasColumn,
        useForeignKey,
        setUseForeignKey,
        useExpMap,
        setUseExpMap,
        processBarLabel,
        openSettingDialog,
        setOpenSettingDialog,
        isCompleted,
        isConvertButtonDisabled,
        processBar,
        downloadFile,
        searchJSON,
        changePaginationRange,
        apply
    } = useCodeTransformDialogData();
    return (
        <div>
            <div id="header">
                <h1>JDBC CODE XFORM REPORT</h1>

                <div id="searchContainer">
                    <input type="text" id="searchByDescription" placeholder="デスクリプションで検索" onKeyUp={searchJSON}/>

                    <select id="searchByType" onChange={searchJSON}>
                        <option value="">SQLタイプ</option>
                        <option value="SELECT">Select</option>
                        <option value="UPDATE">Update</option>
                        <option value="INSERT">Insert</option>
                        <option value="DELETE">Delete</option>
                    </select>
                    <select id="paginationNumber" onChange={changePaginationRange}>
                        <option value="5">1ページのアイテム数</option>
                        <option value="5">5アイテム</option>
                        <option value="10">10アイテム</option>
                        <option value="50">50アイテム</option>
                        <option value="100">100アイテム</option>
                        <option value="200">200アイテム</option>
                        <option value="500">500アイテム</option>
                        <option value="1000">1000アイテム</option>
                    </select>
                </div>
                <div id="page-info"></div>
            </div>

            <div id="container">
                <div id="pagination"></div>
                <div id="loading">
                    <Box  display="flex" flexDirection="column"  alignItems="center" justifyContent="center">
                        <Skeleton variant="rectangular" width={900} height={60} />
                        <Box height="10px"></Box>
                        <Skeleton variant="rectangular" width={900} height={60} />
                        <Box height="10px"></Box>
                        <Skeleton variant="rectangular" width={900} height={60} />
                    </Box>
                </div>
                <div id="jsonDisplay">
                    
                </div>
            </div>

            <div id="notification">Copied to clipboard!</div>
            {processBar &&  <Box id="processBar" sx={{
                position: 'fixed',
                bottom: 16,
                left: 16, 
                zIndex: 1000, 
                paddingLeft: 5,
                paddingRight: 5,
                paddingTop: 2,
                paddingBottom: 2,
                backgroundColor: '#B71C1C',
                borderRadius: 2,
                color: 'white'
                }}  style={fadeInOutStyles}>
                {processBarLabel}
            </Box>}
            {!isCompleted &&
            <Button aria-label="add" sx={{
                position: 'fixed',
                bottom: 16,
                right: 16, 
                zIndex: 1000, 
                padding: 3,
                fontSize: 20,
                color: "white",
                fontWeight: "bold",
                backgroundColor: "#B71C1C",
                borderRadius: 100,
                border: "20px #6e1717 solid",
                }}
                disabled={isConvertButtonDisabled}
                >
                <span>変換</span>
                
            </Button>}
           {isCompleted && <Button aria-label="add" sx={{
                position: 'fixed',
                bottom: 16,
                right: 16, 
                zIndex: 1000, 
                padding: 3,
                fontSize: 12,
                color: "white",
                fontWeight: "bold",
                backgroundColor: "#1b85d1",
                borderRadius: 100,
                border: "20px #2470a6 solid",
                }}
                onClick={downloadFile}
                >
                <div>ダウンロード</div>
                
            </Button>}
            <Dialog
                open={openSettingDialog}
                onClose={()=>{setOpenSettingDialog(false)}}
                aria-labelledby="alert-dialog-title"
                aria-describedby="alert-dialog-description"
                maxWidth="xl"
            >
                <DialogTitle id="alert-dialog-title">
                {<b>設定</b>}
                </DialogTitle>
                
                <IconButton
                aria-label="close"
                onClick={()=>{setOpenSettingDialog(false)}}
                sx={(theme) => ({
                    position: 'absolute',
                    right: 8,
                    top: 8,
                    color: theme.palette.grey[500],
                })}
                >
                <Close />
                </IconButton>
                <DialogContent>
                        <Box display="flex" flexDirection="column">
                        <Box textAlign="center" marginTop={2} paddingTop="50px" sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5}}>
                            <Typography fontWeight={"bold"} textAlign={"left"} marginBottom={1}>アウトプット情報</Typography>
                            <Box marginTop="10px" textAlign="start">
                            <div style={{display: "flex"}}>
                                <InputLabel>Transformのエンコーディング: </InputLabel>
                                <Tooltip title="アウトプットファイルを読み込むためのエンコーディング。" arrow>
                                <InfoIcon fontSize='small'></InfoIcon>
                                </Tooltip>
                            </div>
                            <TextField
                                placeholder='Transformのエンコーディング'
                                fullWidth={true}
                                size="small"
                                value={transformEncoding}
                                onChange={(e) => {setTransformEncoding(e.target.value)}}
                            />
                            </Box>
                            <Box marginTop="10px" textAlign="start">
                            <div style={{display: "flex"}}>
                                <InputLabel>クエリモード: </InputLabel>
                                <Tooltip title="アウトプットの種類を設定します。ENTITY_QUERYの場合、GEF-JDBCのAPIとして変換されます。DIRECT_QUERYの場合、SQL文として変換されます。" arrow>
                                <InfoIcon fontSize='small'></InfoIcon>
                                </Tooltip>
                            </div>
                            </Box>
                            <Box marginTop="10px" textAlign="start">
                            
                            <div style={{display: "flex", alignItems: "center"}}>
                                <FormControlLabel
                                    label="エイリアスカラムを強制する"
                                    control={<Checkbox />}
                                    checked={forceAliasColumn}
                                    onChange={(e) => {setForceAliasColumn((e.target as HTMLInputElement).checked)}}
                                />
                                <Tooltip title="CRUDタイプがSELECTの場合、エイリアスは仮想項目名にするかどうかのフラグ。trueの場合、エイリアスは仮想項目名になります、falseの場合はSQLクエリに指定されるエイリアスになります。" arrow>
                                <InfoIcon fontSize='small'></InfoIcon>
                                </Tooltip>
                            </div>
                            </Box>
                            <Box marginTop="10px" textAlign="start">
                            <div style={{display: "flex", alignItems: "center"}}>
                                <FormControlLabel
                                label="ExpMapを使用する"
                                control={<Checkbox />}
                                checked={useExpMap}
                                onChange={(e) => {setUseExpMap((e.target as HTMLInputElement).checked)}}
                                />
                                <Tooltip title="条件の中にexpMap()のAPIを利用するのフラグ。" arrow>
                                <InfoIcon fontSize='small'></InfoIcon>
                                </Tooltip>
                            </div>
                            </Box>
                            <Box marginTop="10px" textAlign="start">
                            <div style={{display: "flex", alignItems: "center"}}>
                                <FormControlLabel
                                label="外部キーを使用する"
                                control={<Checkbox />}
                                checked={useForeignKey}
                                onChange={(e) => {setUseForeignKey((e.target as HTMLInputElement).checked)}}
                                />
                                <Tooltip title="CRUDタイプがSELECTの場合、join句に仮想表の外部キーを使うかどうかのフラグ。" arrow>
                                <InfoIcon fontSize='small'></InfoIcon>
                                </Tooltip>
                            </div>
                            </Box>
                        </Box>
                    </Box>
                </DialogContent>
                <DialogActions>
                <Button onClick={()=>{apply(); setOpenSettingDialog(false)}} autoFocus>
                    適用
                </Button>
                </DialogActions>
            </Dialog>
        </div>
    );
}

export default CodeTransformDialog;