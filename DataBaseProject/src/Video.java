import java.time.LocalDate; 

public class Video {

    String url, title, description, tags, comedian, postuser;
    LocalDate postDate; 

    public Video() {
    }
    
    public Video(String tags) {
        this.tags = tags;
    }
    
        

    public Video(String url, String title, String description, String tags, String comedian, String postuser) {
        this.url = url;
        this.title = title;
        this.description = description;
        this.tags = tags;
       // this.postDate = postDate;
        this.comedian = comedian;
        this.postuser = postuser;
    }

    public Video(String url, String title, String description, String comedian) {

    	this.url =  url;
    	this.title = title;
    	this.description = description;
    	this.comedian = comedian;
	}

	public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }
    public LocalDate getPostDate() {
        return this.postDate;
    }

    public void setPostDate(LocalDate postDate) {
        this.postDate = postDate;
    }
    public String getComedian() {
        return comedian;
    }

    public void setComedian(String comedian) {
        this.comedian = comedian;
    }
    
    public String getPostuser() {
        return postuser;
    }

    public void setPostuser(String postuser) {
        this.postuser = postuser;
    }
}