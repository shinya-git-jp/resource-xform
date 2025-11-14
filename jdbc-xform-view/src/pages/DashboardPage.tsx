import { useSettingStore } from '../store/setting-store';


export default function DashboardPage({ pathname }: { pathname: string }) {
  const storedSetting = localStorage.getItem('setting');
  if (storedSetting) {
    const setting = JSON.parse( storedSetting);
    const setSetting = useSettingStore((state) => state.setSetting);
    setSetting(setting);
  }
  return (
    <>
      
    </>
  );
  // if (pathname == "/settings") {
  //   return <SettingListPage/>
  // } else if (pathname == "/transform/code") {
  //   return <InputListPage/>
  // } else if (pathname == "/transform/entity") {
  //   return <EntityInputList/>
  // } else {
  //   return <InputListPage/>
  // }
}