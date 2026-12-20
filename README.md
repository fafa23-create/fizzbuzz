# FizzBuzz (Java)
Javaで実装した定番の FizzBuzz プログラムです。

#　概要
1から100までの数字を順に出力し、以下条件に応じて文字列を表示します。
・3の倍数: `Fizz`
・5の倍数: `Buzz`
・15の倍数（3と5の公倍数）: `FizzBuzz`
・それ以外: そのままの数字

#　ファイル構成
src/
 ├── main/
 │    └── Main.java      # プログラムの実行エントリーポイント
 └── FizzBuzz/
      └── FizzBuzz.java  # FizzBuzzの判定・出力処理クラス

#　実行方法
1. src/main/Main.javaをコンパイル・実行します。
2. コンソールに `1` から `100` までの判定結果が出力されます。