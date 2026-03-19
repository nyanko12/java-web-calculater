Web計算機のコード説明

・使用したプログラミング言語
 - java
 - javascript
 - html
 - css

・使用したフレームワーク
 - spring

各ファイルのコードの説明
・CalcApplication.java
内蔵サーバーの起動, 全ファイルをスキャンしインスタンス化, 設定ファイルの自動生成, 各部品の連携等サーバーの起動に伴い必要となる制御を行う．

 - package com.example.calc
 このファイルがcom.example.calcに属していることを宣言．

 - import org.springframework.boot.SpringApplication
 Spring Bootアプリを動かすためのクラスが格納されたライブラリ．

 - import org.springframework.autoconfigure.SpringBootApplication
 アプリの設定を自動で行う機能．この機能を使わない場合pom.xmlに書かれているサーバーの設定をすべて一から書く必要がある．

 - @SpringBootApplication
 「アノテーション」と呼ばれる目印．
 1. SpringBootアプリであること
 2. 設定のおまかせ
 3. 同じパッケージ内の他部品をスキャンし動かす
 以上の3つの役割を果たす．

 - public class CalcApplication
 public: どこからでもこのクラスを参照できる設定
 class: Javaのプログラムの塊であることを示す
 CalcApplication: プログラム自体の名称，ファイル名と一致している必要がある

 - public static void main(String[] args)
 static: インスタンスを作らなくても実行できることを示す，この機能によりインスタンスがない場合にクラス名を指名してメソッドを実行可能になる
 String[] args: コマンドラインからオプションを渡すための引数

 - SpringApplication.run(CalcApplication.class, args);
 Spring Bootのシステムを起動する命令を行う．