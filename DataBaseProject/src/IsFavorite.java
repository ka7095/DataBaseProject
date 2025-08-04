public class IsFavorite {

    String email, comedian;

    public IsFavorite() {
    }

    public IsFavorite(String email, String comedian) {
        this.email = email;
        this.comedian = comedian;
    }

    public IsFavorite(String comedian) {
		this.comedian = comedian;
	}

	public String getEmail() {
        return email;
    }

    public String getComedian() {
        return comedian;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setComedian(String comedian) {
        this.comedian = comedian;
    }
}