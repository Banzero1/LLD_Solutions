package MultiThreading.Qs2;

import java.util.ArrayList;
import java.util.List;

public class Urlfetcher {
    String url;
    public Urlfetcher(String url)
    {
        this.url=url;
    }

    public List<String> fetchurl(){
        List<String>ans=new ArrayList<>();
        ans.add(url+"/data1");
        ans.add(url+"/data2");
        ans.add(url+"/data3");
        return ans;
    }
}
