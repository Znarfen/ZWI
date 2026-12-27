package backend.logic;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import backend.Json;

public class Filesystem {

        private static final Path ROOT = Paths.get("./root").toAbsolutePath().normalize();

        private static File[] getFiles(String path) throws Exception {
                File[] files = new File(path).listFiles();
                if (new File(path).exists()) return (files);
                else {throw new Exception("No path to file");}
        }

        private static String getFileType (String name) {
                String type = "";
                Boolean dot = false;
                for (char c : name.toCharArray()) {
                        if (dot) type += c;
                        if (c == '.') dot = true;
                }
                if (!dot) return "folder";
                return type;
        }

        public static String read(String path) throws Exception{
                Json data = new Json();
                Json metaData;
                int i = 0;

                if (path.startsWith("..")) throw new Exception("Can not acces files outside of '/root'!");

                path = "." + path;

                File[] files;
                files = getFiles(path);

                for (File file : files) {
                        metaData = new Json();
                        metaData.add("name", file.getName());
                        metaData.add("age",  file.lastModified());
                        data.add("file" + (++i), metaData);
                }
                return data.toStr();
        }

        public static String create(String path, String content) throws Exception {
                
                Path target = ROOT.resolve(path).normalize();
                
                if (!target.startsWith(ROOT)) throw new Exception("Invalid path");

                Files.createDirectories(target.getParent());
                Files.writeString(
                        target,
                        content,
                        StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE_NEW,
                        StandardOpenOption.WRITE
                );

                Json data = new Json();
                data.add("success", true);
                data.add("name", target.getFileName().toString());
                data.add("path", ROOT.relativize(target).toString());

                return data.toStr();
        }

}

