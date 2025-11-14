import '../../../styles/report.css';
import Box from '@mui/material/Box';
import { Button, Skeleton } from '@mui/material';
import { useEntityTransformDialogData } from '../hooks/useEntityTransformDialogData';

const fadeInOutStyles = {
    animation: 'fadeInOut 2s infinite',
  };
  
export default function ConfirmationPage() {
    const {
        isCompleted, 
        isConvertButtonDisabled, 
        processBarLabel, 
        processBar, 
        searchJSON, 
        changePaginationRange,
        downloadFile
    } = useEntityTransformDialogData();
    return (
        <div>
            <div id="header">
                <h1>JDBC ENTITY XFORM REPORT</h1>

                <div id="searchContainer">
                    <input type="text" id="searchByDescription" placeholder="デスクリプションで検索" onKeyUp={searchJSON}/>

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
        </div>
    );
}