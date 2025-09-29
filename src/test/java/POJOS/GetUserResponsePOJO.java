package POJOS;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetUserResponsePOJO {
    private DataPOJO data;

    public DataPOJO getData() {
        return data;
    }

    public void setData(DataPOJO data) {
        this.data = data;
    }
}
