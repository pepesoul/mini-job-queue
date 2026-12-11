import java.util.UUID;


public class Job{
    private UUID id;
    private JobType type;
    private JobStatus status;
    private String data;

    public Job(UUID id, JobType type, String data){
        this.id = id;
        this.type = type;
        this.data = data;
        this.status = JobStatus.QUEUED;
    }

    public UUID getId(){
        return id;
    }

    public JobType getType(){
        return type; 
    }

    public JobStatus getStatus(){
        return status;
    }

    public String getData(){
        return data;
    }


}