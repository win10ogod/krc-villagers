# 測試與相容報告

## 環境

- Minecraft 1.21.1、NeoForge 21.1.244、Java 21、Gradle 9.2.1。
- KRC 1.1.4 與 GH 0.1.139，依賴完整清單和 SHA-256 見 `dependencies.lock.json`。
- 伺服器：NeoForge GameTest 專用伺服器。
- 實機：真實 Minecraft 客戶端與整合伺服器，在本專案建立的 Xvfb 顯示環境執行；測試世界位於 `run-ui/`。未操作既有遊戲世界。

## 自動伺服器測試

執行 `bash gradlew runGameTestServer --console=plain`。Gradle 會核對 `@GameTest` 數量與伺服器的成功摘要，若啟動失敗、測試未執行或數量不符，整個工作會失敗。

| 檢查 | 實際驗證 |
| --- | --- |
| 招募 | 每位玩家依序收取 16／20／24 顆；另一位玩家仍從 16 起算。解約不重置，成功才計次，創造免費但計次；世界 SavedData 序列化保留 UUID 次數，選單讀取個別價格。 |
| 腰帶 | 註冊表中 **593 條 RiderDriverItem 腰帶**逐一完成基本裝甲裝備及解除。 |
| 原裝備 | 變身前的鐵頭盔恢復；交付武器的耐久損耗保留。 |
| 存檔 | 附件資料序列化；真正的村民實體存檔、移除、重載；UUID、職業、交易及穿戴物品連結保留。 |
| 形態 | Xtreme 連動安裝 Joker；Trial 在變更前檢查基本形態；已安裝 Trial 可再次變身；不相容的交付不會局部修改腰帶。 |
| 形態效果 | Kuuga Mighty 的 KRC 拳擊效果可作用於村民；外部加入的較強效果在解除時保留。 |
| 戰鬥 | 真正 entity tick 取得敵人；玩家、村民及寵物排除；友方傷害取消。 |
| 倒地／自動恢復 | 致命傷轉為倒地；實際等待隨機 3600～6000 刻後由 entity tick 恢復半血；提前恢復、舊救援封包和食物不能跳過等待。重載保留期限；舊倒地存檔首次載入建立期限。 |
| 騎士拳／踢 | GH 橋接開始原生 KRC 技能、單次扣能量 100／150；原技能 tick 啟動；重複施放拒絕。 |
| 失敗施放 | 停用、未知技能與不足能量不扣費。 |
| Clock Up | 原 KRC 起手、淨扣 50 能量、TimeClock 真實降低時間速度；施放鎖清理，結束時恢復時間並移除自身計時項。 |
| 時停 | Odin 識別、TimeClock 真實暫停、扣 100 能量與清理；第二名施法者不搶占，也不扣費；原有白名單保留。 |
| 通用變身封包註冊 | 專用伺服器啟動後，10 個客戶端方向與 6 個伺服器方向封包均保留 codec，未因客戶端類別隔離而略過註冊。 |
| 自訂按鍵管理封包 | 不需潛行即可開啟管理，仍檢查主人權限；拒絕超距離、隔牆、旁觀／死亡玩家、失效／非村民目標及已有交易者；重複請求不替換既有容器。 |
| 多人權限邏輯 | 兩個伺服器玩家物件分別操作：非招募者、錯誤視窗及超距離封包拒絕；招募者操作成功。 |
| 武器保管 | 525 種已註冊劍、工具、弓弩及 KRC 槍械逐一通過原版交易結束與骨粉工作展示；實際交易預覽、空主手重載、倒地、解約單次返還、正常耐久損壞另有斷言。 |
| 裝甲回血 | 真實 entity tick 比較基本 Gaim、Golden Ringo 與無回血的 Kuuga；驗證飽和回血、額外再生、解除後停止，以及停用 naturalRegeneration 時不透過飽和回血。 |
| 備用形態 | 同槽 Golden／Black Ringo 同時存放；受傷選較強再生、冷卻／開關／存檔、缺少 Kachidoki 時不能直接變 Kiwami、具備前置後成功。變身中的真實選單轉移與伺服器權限檢查。 |
| 遠程武器 | 原版弓／弩、Musou Saber、Neo GM-01 Scorpion 對實際敵人射擊命中；消耗真彈藥及耐久、保持距離、無彈藥不空生箭矢、射線友方阻擋；兩名村民的 Neo 槍械獨立冷卻與彈匣存檔。 |
| 遠程射速 | Musou Saber 與 Neo GM-01 Scorpion 連續射擊的每次間隔至少 20 刻；換槍不能跳過，村民冷卻也會保存。 |
| 食物回血 | 滿血不吃、麵包回 5 點生命、100 刻間隔、保存冷卻、武器不被替換；湯保留碗、金蘋果保留再生、蜂蜜清除中毒並保留瓶子。 |
| 玩家誤傷與速度 | 招募者、其他玩家及玩家箭矢無法造成傷害；未招募村民與敵怪傷害維持。移速乘以 0.75，不會重複疊加，解約移除減速。 |
| 游泳 | 跟隨、駐守、自由生活三名村民由深水中浮起並抵達乾燥岸邊，回復空氣且沒有溺水掉血。 |
| 原版生活 | 無戰鬥的自由生活模式恢復原版 Brain；駐守模式取得行為控制。 |

這些測試目前共 **55 項**（1.3.1 時為 52 項）。1.3.1 執行結果收錄在 [測試結果摘要](test-results.md)。本次伺服器日誌保留於本機 `.work/workflow-repair/villagers-tests.log`；後續自動建置的日誌由 Actions 的 `diagnostics` artifact 提供，不納入 Git 倉庫或專案原始碼 ZIP。

## 實機與畫面

執行 `xvfb-run -a -s '-screen 0 1280x800x24' bash gradlew runClient -PuiSmoke --console=plain`。測試程式位於 `src/gametest/`，不會打包進正式模組。鍵鼠輸入透過 `scripts/live-input.py` 使用系統 Python 3、libX11 與 libXtst，只操作此次 `xvfb-run` 的獨立顯示環境。

實機流程以真正的互動／容器封包開啟原版交易、Shift＋右鍵管理、招募、交付腰帶，並以畫面座標點擊行為按鈕。GUI 比例 3 時縮放整個容器與滑鼠座標，確認駐守選擇到達伺服器。戰鬥階段由 GH AI 自行決定技能，不以直接呼叫技能冒充自動戰鬥。

測試世界使用創造模式玩家、固定位置且無 AI 的敵人，以及測試用生命和能量設定。為驗證時停，測試程式另外為同一村民交付 Odin 腰帶；此段檢查自動技能與連線客戶端，不重複測試 Odin 的拖放操作。生存模式實際收費亦由伺服器測試覆蓋。另在真實客戶端交付兩枚同槽鎖種、按鈕開啟自動換形態、確認 Black Ringo 與回血同步，並確認 Musou Saber 遠程射擊及返還。

按鍵流程以原版按鍵設定畫面改成 N，重新載入選項驗證保存，再以獨立 Xvfb 的原生鍵鼠事件開啟管理。檢查舊 Shift＋右鍵不再開啟管理、普通右鍵仍可交易，然後改成滑鼠中鍵、按 Esc 取消綁定、按原版「重設」還原並再次開啟。GUI 開啟時和準星未指向村民時，管理快捷鍵不啟用。

1.3.0 的圖形流程在生存模式完成第三次招募（扣 24 顆），以容器封包交付食物與武器，驗證麵包消耗、回血間隔、滿血停止及玩家攻擊保護。倒地 UI 先顯示原期限的倒數，再將此測試場景的期限提前以驗證恢復同步；完整 3～5 分鐘的遊戲刻等待另由 GameTest 執行，沒有修改正式規則。

| 證據 | 畫面 |
| --- | --- |
| 普通右鍵原版交易 | [01-vanilla-trading.png](../evidence/01-vanilla-trading.png) |
| Shift＋右鍵管理 | [02-recruitment.png](../evidence/02-recruitment.png) |
| 繁體中文裝備和行為 | [03-equipment-and-controls.png](../evidence/03-equipment-and-controls.png) |
| 變身後管理狀態 | [04-transformed-menu.png](../evidence/04-transformed-menu.png) |
| 完整 Kuuga 裝甲 | [05-full-rider-armor.png](../evidence/05-full-rider-armor.png) |
| GH 自動騎士拳 | [06-native-combat-rider_punch.png](../evidence/06-native-combat-rider_punch.png) |
| GH 自動騎士踢起手 | [07-rider-kick.png](../evidence/07-rider-kick.png) |
| 倒地 | [08-downed-companion.png](../evidence/08-downed-companion.png) |
| GUI 比例 3 | [09-compact-gui-scale-3.png](../evidence/09-compact-gui-scale-3.png) |
| 騎士踢過程 | [10-rider-kick-strike.png](../evidence/10-rider-kick-strike.png) |
| 自動恢復後 | [11-rescued-companion.png](../evidence/11-rescued-companion.png) |
| Odin 自動時停 | [12-odin-time-stop.png](../evidence/12-odin-time-stop.png) |
| 解約恢復村民 | [13-released-villager.png](../evidence/13-released-villager.png) |
| 變身中交付兩枚鎖種 | [14-gaim-reserve-forms.png](../evidence/14-gaim-reserve-forms.png) |
| 自動 Black Ringo 與回血 | [15-gaim-auto-healing.png](../evidence/15-gaim-auto-healing.png) |
| 鎧武遠程戰鬥 | [16-gaim-ranged-combat.png](../evidence/16-gaim-ranged-combat.png) |
| 原版按鍵設定中的預設組合 | [17-default-key-binding.png](../evidence/17-default-key-binding.png) |
| 改成 N 並重新載入設定 | [18-rebound-key-setting.png](../evidence/18-rebound-key-setting.png) |
| 自訂鍵盤鍵開啟管理 | [19-rebound-management.png](../evidence/19-rebound-management.png) |
| 改成單獨滑鼠中鍵 | [20-mouse-key-setting.png](../evidence/20-mouse-key-setting.png) |
| 倒地自動恢復倒數 | [21-downed-recovery-countdown.png](../evidence/21-downed-recovery-countdown.png) |
| 第三次招募價格 | [22-progressive-recruitment.png](../evidence/22-progressive-recruitment.png) |
| 食物回血並保留武器 | [23-food-healing.png](../evidence/23-food-healing.png) |
| 玩家攻擊後同伴仍滿血 | [24-protected-companion.png](../evidence/24-protected-companion.png) |

客戶端執行結果收錄在 [測試結果摘要](test-results.md)，成功標記為 `KRC_VILLAGERS_LIVE_OK`。完整日誌保留於本機 `.work/workflow-repair/villagers-client.log`，不納入 Git 倉庫或專案原始碼 ZIP。截圖顯示外觀，技能開始、狀態清理與物品數量另有狀態斷言；時停亦檢查客戶端的 TimeClock 暫停狀態，以及解約後的客戶端恢復狀態。

以上圖形客戶端證據使用 1.3.1 的鎖定依賴組合。依賴自動更新的發布條件為編譯及全部伺服器 GameTest 通過，不代表逐版重跑了圖形客戶端或完整模組包遊玩。

## 版本相容處理

以下修正都在本附屬模組內；提供的兩個原始 JAR 未被修改。

1. GH 0.1.139 的 `MightyCombatService.init` 使用 `Dist.CLIENT.isClient()`，在專用伺服器仍得到 true。Mixin 改為查詢實際執行側，保留共用事件與技能註冊。
2. Mob Player Animator 1.4.0 的建構子無條件建立客戶端設定畫面 lambda，專用伺服器會解析到 `Screen` 類別。僅在專用伺服器保留原建構子的共用 `MobPlayerAnimator.init()`；客戶端建構子保留原樣。相容插件檢查建構子簽章與原初始化呼叫；版本範圍限定 1.4.0。
3. GH 的生物騎士辨識加入「已招募、完整變身、未倒地且變身鎖已結束的村民」。KRC 的原生 LivingEntity mixin 持續負責腰帶與技能 tick，附屬模組沒有重複執行 tick。
4. KRC 的部分技能入口要求玩家，及 `shrink` 缺少執行分派，使用僅作用於招募村民的適配。形態效果亦只針對招募村民接上完整效果列表。
5. TimeClock 4.7 的 `removeAbilityTick` 以物件身分比較 ID。本模組僅對自身計時 ID 使用值相等清理，避免取消後仍殘留計時器，日後影響其他施法者。其他施法者接管時間時不強制重設對方的時間狀態。
6. GH 的 `NetworkHandler.registerPayloads` 以直接方法參考連結客戶端處理器，v634 會在專用伺服器載入客戶端 `Input` 而失敗。僅在實體專用伺服器替換客戶端方向處理器的連結；封包型別、codec 與伺服器方向處理器均保留。圖形客戶端保留原始處理器，已重跑動畫、戰鬥與按鍵流程。

## 驗證範圍

- 593 條腰帶的覆蓋是**基本裝甲裝備／解除**，不是逐一渲染所有衍生形態。完整視覺實測為 Kuuga、Odin 與 Gaim／Black Ringo；資料驅動的形態連動另有 W／Accel 測試。
- 多人檢查覆蓋伺服器權限與真實客戶端封包；未同時啟動兩個圖形客戶端，也未在原有完整大型模組包逐項遊玩。
- `RiderFormChangeItem` 的標準相容、前置物品、前置形態、重設、連動槽位與原 KRC 腰帶更新路徑均有接入。若其他附屬模組把新形態邏輯完全寫在玩家專用 `Item.use` 覆寫中，需為該項新增村民適配。
- 遠程接入原版 BowItem／CrossbowItem、KRC BaseBlasterItem 的已實作彈種，以及 NeoBaseBlasterItem、NewBaseBlasterItem 的原生 fire 路徑；其他主手武器仍可近戰。這些適配未使用假玩家；其他附屬模組若有獨立的玩家專用右鍵邏輯，需按其介面另行接入。
- 測試載入時，GH 內針對未安裝 LittleJoys／Super Sentai 的配方，以及 KRC 部分原始配方會產生 `RecipeManager` 錯誤訊息；相關資源 ID 和原始錯誤保留在日誌。它們未阻止本次遊戲載入與功能驗證。
