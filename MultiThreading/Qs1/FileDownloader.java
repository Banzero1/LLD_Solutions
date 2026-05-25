
package MultiThreading.Qs1;

import java.io.File;
import java.util.concurrent.Callable;

class FileDownloader implements Callable<Integer>{

    private String name;
    private String id;
    FileDownloader(String name, String id)
    {
        this.name=name;
        this.id=id;
    }

    @Override
    public Integer call() throws Exception{
        
        for(int i=0;i<10;i++)
        {
            Thread.sleep(1000);
            System.out.println("Downloading file "+name+" with id "+id+" progress: "+(i+1)*10+"%");
        }
        System.out.println(name + " download completed.");

        return 1;
    }
}