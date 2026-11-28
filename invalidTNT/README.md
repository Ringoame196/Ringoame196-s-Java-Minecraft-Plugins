# invalidTNT

`invalidTNT` は、`gamerule mobGriefing` が **false** に設定されているワールドで、TNTによる爆発を無効化するシンプルなSpigotプラグインです。

通常の `mobGriefing` では防げないTNTの設置・起爆を防止し、ワールドの保護を補助します。

---

## 特徴

* `mobGriefing` が **false** のワールドで動作
* 着火されたTNT（Primed TNT）を自動で削除
* TNT付きトロッコ（TNT Minecart）の生成を自動で削除
* 設定ファイル不要
* コマンド・権限不要

---

## 動作

### `gamerule mobGriefing true`

通常通りTNT・TNT付きトロッコを使用できます。

### `gamerule mobGriefing false`

* 着火されたTNTは即座に削除されます。
* TNT付きトロッコは生成時に削除されます。

そのため、TNTによる爆発を防止できます。

---

## 対応環境

* Minecraft 1.14
* Spigot

---

## コマンド

このプラグインにはコマンドはありません。

---

## 権限

このプラグインには権限（Permission）はありません。

---

## インストール

1. プラグイン（`.jar`）をダウンロードします。
2. サーバーの `plugins` フォルダへ配置します。
3. サーバーを起動、または再起動してください。

---
