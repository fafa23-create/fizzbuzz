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
src/fizzbuzz内のフォルダをコンパイル後、実行します。

※コマンド
1.cd ~/XXX/java-practice             //java-practiceフォルダへ移動
2.javac -d out src/fizzbuzz/*.java  //全ファイルをコンパイル
3.java -cp out fizzbuzz.Main        //プログラムの実行

#　実行結果
コンソールに `1` から `100` までの判定結果が出力されます。

※例：
1
2
Fizz
4
Buzz
Fizz
7
8
Fizz
Buzz
11
Fizz
13
14
FizzBuzz

#　動作環境
25.0.5.1 LTS

#　工夫した点
・計算と出力を分けることでJUnitでのテストをやりやすくした