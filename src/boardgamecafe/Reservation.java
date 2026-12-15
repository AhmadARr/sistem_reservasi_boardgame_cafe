package boardgamecafe;

public class Reservation {
    String kodeBooking;
    String namaPemesan;
    String kodeGame;
    String namaGame;

    public Reservation(String kodeBooking, String namaPemesan, String kodeGame, String namaGame) {
        this.kodeBooking = kodeBooking;
        this.namaPemesan = namaPemesan;
        this.kodeGame = kodeGame;
        this.namaGame = namaGame;
    }
}