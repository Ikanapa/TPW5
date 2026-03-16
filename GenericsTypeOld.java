public class GenericsTypeOld { private Object t; //Dengan tipe Object, field ini bisa menyimpan nilai bertipe apa pun.
public Object get() { return t;
}

public void set(Object t) //Menerima parameter bertipe Object, bisa memanggil type.set("Java"), type.set(123), atau type.set(new Object()) yang artinya tidak ada batasan tipe
{ this.t = t;
}
public static void main(String args[]) { GenericsTypeOld type = new GenericsTypeOld(); type.set("Java");
String str = (String) type.get(); // type casting, error prone and can cause ClassCastException
}
}

// untuk baris 9 harus melakukan casting manual ke tipe yang diinginkan, namun jika yang di set sebelumnya adalah int, bukan string, baris tsb akan melempar ClassCastException saat runtime