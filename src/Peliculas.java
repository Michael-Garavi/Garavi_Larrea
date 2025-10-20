public class Peliculas {
    private String PIRATAS;
    private String NARUTO;
    private String ANTMAN;

    public Peliculas(String PIRATAS, String NARUTO, String ANTMAN) {
        this.PIRATAS = PIRATAS;
        this.NARUTO = NARUTO;
        this.ANTMAN = ANTMAN;
    }

    public String getPIRATAS() {
        return PIRATAS;
    }

    public void setPIRATAS(String PIRATAS) {
        this.PIRATAS = PIRATAS;
    }

    public String getNARUTO() {
        return NARUTO;
    }

    public void setNARUTO(String NARUTO) {
        this.NARUTO = NARUTO;
    }

    public String getANTMAN() {
        return ANTMAN;
    }

    public void setANTMAN(String ANTMAN) {
        this.ANTMAN = ANTMAN;
    }

    @Override
    public String toString() {
        return "Peliculas{" +
                "PIRATAS='" + PIRATAS +
        ", NARUTO='" + NARUTO +
        ", ANTMAN='" + ANTMAN ;
    }
}
