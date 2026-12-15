package boardgamecafe;

public class WaitingNode {
    String namaPemesan;
    String kodeGame;
    WaitingNode next;

    public WaitingNode(String namaPemesan, String kodeGame) {
        this.namaPemesan = namaPemesan;
        this.kodeGame = kodeGame;
        this.next = null;
    }
}