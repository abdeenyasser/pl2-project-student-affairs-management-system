package io; import java.io.*; import java.nio.charset.StandardCharsets; import java.nio.file.*; import java.util.*; public class FileManager {
 public List<String> readLines(String path){try{Path p=Paths.get(path);return Files.exists(p)?Files.readAllLines(p,StandardCharsets.UTF_8):new ArrayList<>();}catch(IOException e){throw new IllegalStateException("Read failed: "+path,e);}}
 public void writeLines(String path,List<String> lines){try{Path p=Paths.get(path);if(p.getParent()!=null)Files.createDirectories(p.getParent());Files.write(p,lines,StandardCharsets.UTF_8);}catch(IOException e){throw new IllegalStateException("Write failed: "+path,e);}}
}
