package backend;

import java.util.List;

import javax.naming.NameNotFoundException;

import java.util.ArrayList;

public class Json {

    List<String> keys = new ArrayList<>();
    List<String> value = new ArrayList<>();

    /**
     * Add a key (and a value that will be asosieted with that key)
     * 
     * @param name Name of the key
     * @param value Assosieted value
     */
    private void add(String name, String value, Boolean isString) {
        this.keys.add(name);
        if (isString) this.value.add('"' + value + '"');
        else this.value.add(value);
    }
    public void add(String name, String value) {add(name, value, true);}
    public void add(String name, Integer value) {add(name, value.toString(), false);}
    public void add(String name, Float value) {add(name, value.toString(), false);}
    public void add(String name, Long value) {add(name, value.toString(), false);}
    public void add(String name, Boolean value) {add(name, value.toString(), false);}
    public void add(String name) {add(name, null, false);}
    public void add(String name, Json value) {add(name, value.toStr(), false);}

    /**
     * Set a value to a key
     * 
     * @param key the key to change or add a value to
     * @param value the new value of the key
     */
    private void setValue(String key, String value, boolean isString) {
        try {
            this.value.set(getIndex(key), value);
            if (isString) this.value.set(getIndex(key), '"' + value + '"');
            else this.value.set(getIndex(key), value);
        } catch (Exception e) {
            System.err.println(e);
        }
    }
    public void setValue(String name, String value) {setValue(name, value, true);}
    public void setValue(String name, Integer value) {setValue(name, value.toString(), false);}
    public void setValue(String name, Float value) {setValue(name, value.toString(), false);}
    public void setValue(String name, Long value) {setValue(name, value.toString(), false);}
    public void setValue(String name, Boolean value) {setValue(name, value.toString(), false);}
    public void setValue(String name) {setValue(name, null, false);}

    /**
     * check the value of a key
     * 
     * @param key to check
     * @return value of the key
     * @throws NameNotFoundException
     */
    public String valueOf(String key) throws NameNotFoundException {
        String value = this.value.get(getIndex(key));
        if (value.contains("\"")) {
            String s = "";
            for (char c : value.toCharArray()) if (c != '"') s += c;
            return s;
        } else return value;
    }

    /**
     * check the index of a key
     * 
     * @param key name of a key
     * @return the position of where in the list a key is located.
     * @throws NameNotFoundException
     */
    private int getIndex(String key) throws NameNotFoundException {
        for (int i = 0; i < this.keys.size(); i++) {
            if (key.equals(this.keys.get(i))) return i;
        }
        throw new NameNotFoundException("Key, '" + key + "' do not exists");
    }

    /**
     * from a string that represents/is json to json
     * 
     * dumb can not understand that json can be in json
     * 
     * @param jString string to be converted
     */
    public void strToJson(String jString) {

        String key;
        String value;
        String line;

        for (int i = 0; i < jString.split(",").length; i++) {
            key = "";
            value = "";
            line = "";

            for (char c : jString.split(",")[i].toCharArray()) if (c != ' ') line += c;

            String[] parts = line.split(":");

            if (parts.length != 2) throw new IllegalArgumentException("Wrong numbers of arguments in JSON on line " + i+1);

            for (char c : parts[0].toCharArray()) if (c != '"' && c != '\'' && c != '{' && c != '}' && c!='\n') key += c;
            for (char c : parts[1].toCharArray()) if (c != '"' && c != '\'' && c != '{' && c != '}' && c!='\n') value += c;

            this.keys.add(key);
            this.value.add(value);
        }
    }

    /**
     * From json to string that looks like json
     * 
     * @return string json thing
     */
    public String toStr() {

        String s = "\n{";
        for (int i = 0; i < this.keys.size(); i++) {
            if (i != 0) s += ",";
            s += "\n\t\"" + keys.get(i) + "\" : " + value.get(i) + "";

        }
        s += "}\n";

        return s;
    }
}

