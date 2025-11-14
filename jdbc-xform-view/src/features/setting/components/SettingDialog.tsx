import * as React from 'react';
import Box from '@mui/material/Box';
import { Button, Checkbox, Dialog, FormControlLabel, IconButton, TextField, Toolbar, Typography } from '@mui/material';
import { readYaml, SettingSchemaInput } from '../../../utils/utils';
import useSettingDialogData from '../hooks/useSettingDialogData';
import { Close } from '@mui/icons-material';
import Tab from '@mui/material/Tab';
import TabContext from '@mui/lab/TabContext';
import TabList from '@mui/lab/TabList';
import TabPanel from '@mui/lab/TabPanel';
import { boolean, object, string } from 'zod';
import CustomLabel from '../../../components/CustomLabel';

interface SettingDialogProps {
  open: boolean;
  initialSetting: Setting;
  onSubmit: (setting: Setting) => void;
  onClose: () => void;
}

export const SettingDialog : React.FC<SettingDialogProps>  = ({open, initialSetting, onSubmit, onClose}) => {
  const {
    setting,
    setTransformEncoding,
    setForceAliasColumn,
    setUseForeignKey,
    setUseExpMap,
    setEntityQuery,
    setSetting,
  } = useSettingDialogData(initialSetting);
  const fileInputRef = React.useRef(null);
  const parsedData = (data: any) => {
    try {
      SettingSchemaInput.parse(data);
      setSetting({
        ...setting,
            transform: {
              encoding: data.transform.encoding ? data.transform.encoding : "UTF-8",
              forceAliasColumn: data.transform.forceAliasColumn,
              entityQuery: data.transform.entityQuery,
              useForeignKey: data.transform.useForeignKey,
              useExpMap: data.transform.useExpMap
            }
      });
      alert("インポートが成功しました。");
    } catch(exception) {
      alert("フォーマットは違います");
    }
   
  }
  const handleImportFile = () => {
    fileInputRef.current.click();
  };
  const handleFileChange = (event) => {
    const file = event.target.files[0];
    if (file) {
      readYaml(file, parsedData);
    }
  };
  const [tabIndex, setTabIndex] = React.useState('1');
  const handleChange = (event: React.SyntheticEvent, newValue: string) => {
    setTabIndex(newValue);
  };
  const [errorField, setErrorField] = React.useState<string>("");
  const validateForm = async (setting: Setting) => {
    let settingSchema = object({
      id: string().min(1, "「ID」は必須項目です。"),
      savedName: string().min(1, "「保存名」は必須項目です。"),
      transform: object({
        encoding: string().default("UTF-8"),
        forceAliasColumn: boolean().default(false),
        entityQuery: boolean().default(true),
        useForeignKey: boolean().default(false),
        useExpMap: boolean().default(false)
      }),
      savedTime: string().default(new Date().toLocaleString())
    });

    // parse and assert validity
    return await settingSchema.safeParse(setting);
  }
  const requiredRefs = {
    db: {
      url: React.useRef<HTMLInputElement>(null),
      schema: React.useRef<HTMLInputElement>(null),
      dbType: React.useRef<HTMLInputElement>(null),
      username: React.useRef<HTMLInputElement>(null),
      password: React.useRef<HTMLInputElement>(null),
    },
    reservedWords: {
      primaryKey: React.useRef<HTMLInputElement>(null),
      exclusiveKey: React.useRef<HTMLInputElement>(null),
      companyCodeKey: React.useRef<HTMLInputElement>(null),
      insertedUserIDKey: React.useRef<HTMLInputElement>(null),
      insertedDateKey: React.useRef<HTMLInputElement>(null),
      updatedUserIDKey: React.useRef<HTMLInputElement>(null),
      updatedDateKey: React.useRef<HTMLInputElement>(null),
    },
    locale: {
      current: React.useRef<HTMLInputElement>(null),
      mapping: {
        country1: React.useRef<HTMLInputElement>(null),
      }
    }
  };
  const onCloseDialog = ()=> {
    setErrorField("");
    onClose();
  }
  return (
    <Dialog
      fullScreen
      open={open}
      onClose={onCloseDialog}
    >
      <Box sx={{ position: 'relative', backgroundColor: "white", color: "#1b85d1", borderBottom: "solid", borderBottomWidth: "0.5px", borderBottomColor: "black"}}>
        <Toolbar>
            <IconButton
              edge="start"
              color="inherit"
              onClick={onCloseDialog}
              aria-label="close"
            >
              <Close />
            </IconButton>
            <Typography sx={{ ml: 2, flex: 1 }} variant="h6" fontWeight="bold" component="div">
              変換設定の新規作成
            </Typography>
          </Toolbar>
        </Box>
        <Box sx={{padding: 5}}>
      <Box textAlign="center" paddingTop="5px" component={"form"} onSubmit={async (e) => {
        e.preventDefault();
        const name = prompt("変換設定の保存名を入力してください:", setting.savedName);
        if (name === null) {
          return;
        }
        const validatedResult = await validateForm({...setting, savedName: name});
        if (!validatedResult.success) {
          const errorPath = validatedResult.error.errors[0].path;
          setErrorField(errorPath.join('.'));
          let ref = requiredRefs;
          let tabToSet = tabIndex;
          if (errorPath[0] === "db") tabToSet = "1";
          else if (errorPath[0] === "locale") tabToSet = "2";
          else if (errorPath[0] === "reservedWords") tabToSet = "3";
          else if (errorPath[0] === "transform") tabToSet = "4";

          for (const key of errorPath) {
            if (ref[key]) ref = ref[key];
          }
          alert(validatedResult.error.errors[0].message);
          
          if (tabToSet !== tabIndex) {
            setTabIndex(tabToSet);
            setTimeout(() => {
              if (ref && 'current' in ref && ref.current) {
                (ref.current as HTMLInputElement).focus();
              }
            }, 100); 
          } else {
             if (ref && 'current' in ref && ref.current) {
              (ref.current as HTMLInputElement).focus();
            }
          }
         
          return;
      } else {
        setErrorField("");
      } 
        const validatedSetting = validatedResult.data;
        if (name !== null) {
          onSubmit({
              id: setting.id,
              savedName: name,
              savedTime: new Date().toLocaleString(),
              transform: {
                encoding: setting.transform.encoding ? setting.transform.encoding : "UTF-8",
                forceAliasColumn: setting.transform.forceAliasColumn,
                entityQuery: setting.transform.entityQuery,
                useForeignKey: setting.transform.useForeignKey,
                useExpMap: setting.transform.useExpMap
              }
          });
          onClose();
        } 
      }}>
        
        <Box display="flex" flexDirection="row-reverse" gap="5px" textAlign={"right"} marginBottom={"10px"}>
          <Button variant='outlined' type='submit'>保存</Button>
          <input
              ref={fileInputRef}
              type="file"
              test-id="fileInputSettingDialog"
              accept=".yaml, .yml" 
              style={{ display: 'none' }} 
              onChange={handleFileChange}
            />
            <Button variant='outlined' onClick={handleImportFile}>インポート(コマンドライン版のyamlファイル)</Button>
        </Box>  
        <Box display="flex" flexDirection="column">
            {/* <Box marginTop="30px" marginBottom="15px" textAlign="start">
              <div style={{display: "flex", textAlign: "center"}}>
                <InputLabel required>設定名: </InputLabel>
                <Tooltip title="識別するための名前になります。" arrow>
                  <InfoIcon fontSize='small'></InfoIcon>
                </Tooltip>
              </div>
              <TextField
                required
                placeholder='設定名'
                fullWidth={true}
                size="small"
                value={setting.savedName}
                onChange={(e) => {setSavedName(e.target.value)}}
              />
            </Box> */}
          <Box paddingTop="50px" textAlign={"left"} sx={{border: "1px solid #c9cdd1", paddingLeft: 3, paddingRight: 3, paddingTop: 2, paddingBottom: 2, borderRadius: 5}}>
            <TabContext value={tabIndex}>
              <Box sx={{ borderBottom: 1, borderColor: 'divider' }}>
                <TabList onChange={handleChange} aria-label="lab API tabs example">
                  <Tab label="出力設定" value="1" />
                </TabList>
              </Box>
              <TabPanel value="1">
                <Typography textAlign={"left"} fontSize={14} sx={{color: "#999797"}}marginBottom={2}>
                  このタブは変換されたアウトプットのフォーマットに関係する項目です。
                </Typography>
                <Box marginTop="10px" textAlign="start">
                  <CustomLabel label={"ダウンロードされたファイルのエンコーディング: "} tooltipText={"ダウンロードされたファイルのエンコーディングになります。"}/>
                  
                  <TextField
                    placeholder='ダウンロードされたファイルのエンコーディング'
                    fullWidth={true}
                    data-testid="transform-encoding"
                    name="ダウンロードされたファイルのエンコーディング"
                    size="small"
                    value={setting.transform.encoding}
                    onChange={(e) => {setTransformEncoding(e.target.value)}}
                  />
                </Box>
                <Box marginTop="10px" textAlign="start">
                  
                  <div style={{display: "flex", flexDirection: "column"}}>
                    <FormControlLabel
                        label={<b>項目のエイリアスを仮想項目名に上書きする</b>}
                        control={<Checkbox />}
                        checked={setting.transform.forceAliasColumn}
                        onChange={(e) => {setForceAliasColumn((e.target as HTMLInputElement).checked)}}
                      />
                      <Typography fontSize={12} sx={{color: "#999797"}}>変換されたGEF-JDBCのAPIコードが、SELECT句の場合、項目のエイリアスを仮想表項目名に上書きします。trueの場合、エイリアスは仮想項目名になります、falseの場合はSQLクエリに指定されるエイリアスになります。</Typography>
                  </div>
                </Box>
                <Box marginTop="10px" textAlign="start">
                  <div style={{display: "flex", flexDirection: "column"}}>
                    <FormControlLabel
                      label={<b>引数の値をバインドする際にMapを使用するかどうか</b>}
                      control={<Checkbox />}
                      checked={setting.transform.useExpMap}
                      onChange={(e) => {setUseExpMap((e.target as HTMLInputElement).checked)}}
                    />
                    <Typography fontSize={12} sx={{color: "#999797"}}>変換されたGEF-JDBCのAPIコードにある引数の値はMapにするか、それともMAPにするか？ TRUEの場合はMAPになります。FALSEの場合は配列になります。</Typography>
                  </div>
                </Box>
                <Box marginTop="10px" textAlign="start">
                  <div style={{display: "flex", flexDirection: "column"}}>
                    <FormControlLabel
                      label={<b>エンティティ定義の外部キーを使用する</b>}
                      control={<Checkbox />}
                      checked={setting.transform.useForeignKey}
                      onChange={(e) => {setUseForeignKey((e.target as HTMLInputElement).checked)}}
                    />
                    <Typography fontSize={12} sx={{color: "#999797"}}>変換されたGEF-JDBCのAPIコードにエンティティ定義にある外部キーの情報を
使用するかどうか。使用する場合、join句の条件はエンティティ定義の外部キー名を使用します。</Typography>
                  </div>
                </Box>
                
                <Box marginTop="10px" textAlign="start">
                  <div style={{display: "flex", flexDirection: "column"}}>
                    <FormControlLabel
                      label={<b>SQL処理にエンティティ定義情報を使用する</b>}
                      control={<Checkbox />}
                      disabled={true}
                      checked={setting.transform.entityQuery}
                      onChange={(e) => {setEntityQuery((e.target as HTMLInputElement).checked)}}
                    />
                    <Typography fontSize={12} sx={{color: "#999797"}}>変換されたGEF-JDBCのAPIコードはエンティティ定義情報を使用する場合、
GEF-JDBCのエンティティクエリＡＰＩを使用し、実行する時にエンティティ定義にある情報を使用することになります。使用しない場合、ダイレクトクエリを使用し、エンティティ定義にある情報を利用せず、SQLを実行します。
エンティティ定義を使用する場合、GEF-JDBCの特定な機能を得られます。</Typography>
                  </div>
                </Box>
              </TabPanel>
            </TabContext>
          </Box>
        </Box>
      </Box>
    </Box>
    
    <div id="loadingOverlay2" className="overlay">
        <div style={{display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', height: '100%'}}>
            <div className="spinner"></div>
            <div style={{ paddingLeft: '20px', paddingTop: '20px' }}>確認中...</div>
        </div>
    </div>
  </Dialog>
  );
}

export default SettingDialog;