public class PencarianDataPeringkat {
    public static void main(String[] args) {
        try {
            String [] data = new String [5] ;
            data [0] = "Zakia";
            data [1] = "Elisabeth";
            data [2] = "Sultan";
            data [3] = "Paulus";
            data [4] = "Ruswan";
            //simulator
            int i = 8;
            int indexCari = i -1;
            System.out.println("Nama pada peringkat ke-" + i + " adalah " + data [indexCari]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Nama tidak ditemukan!" + e.getMessage());
        }
    }
}

