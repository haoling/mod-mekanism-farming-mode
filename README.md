# mod-mekanism-farming-mode

Mekanism のメカツール「耕作ユニット」に、**地面を右クリックしたときの動作**を選ぶスライダーを足す mod です。右クリックが続いても、道が農地に変わってしまうことがなくなります。

モジュール設定の「耕作半径」の下に「地面への動作」が増えます。

| 値 | 動作 |
| --- | --- |
| 無効 | 道にも農地にもしない |
| 道（既定） | 道にするだけ。もう一度右クリックしても農地にならない |
| 農地 | 1 回の右クリックで農地にする。道も農地にできる |

原木の皮むき、銅のさび落とし、焚き火の消火は、どの値でも Mekanism 本来のままです。範囲は「耕作半径」に従います。

NeoForge 1.21.1 / Mekanism 10.7 以降が必要です。**サーバーとクライアントの両方**に入れてください。

## 仕組み
Mixin で `ModuleDataBuilder.addInstalledCountConfig` に設定を足し、`ModuleFarmingUnit` の `flattenAOE` と `tillAOE` を、選んでいないときだけ飛ばします。Mekanism の内部実装に依存するため、更新したら動作確認が必要です。

## ビルド
`./gradlew build` で `build/libs/farmingmode-*.jar` ができます。タグ `v*` の push か Actions の Release 手動実行で Release に jar が付きます。
