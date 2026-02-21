public class Sample {
public static void main(String[] args) {
SubClass sub = new SubClass(); sub.test();
}
}
// public SubClass(String val2) { super(val2); }のデフォルトコンストラクタ
// public SubClass() { super(); }は引数なしで追加サブクラスは引数あるからコンパイルエラー