package org.MyLib;

public record PDF(String name, String path, int numberOfPages) {
    public String toString() {
        return "PDF{" +
                "name='" + name + '\'' +
                ", path='" + path + '\'' +
                ", numberOfPages=" + numberOfPages +
                "} ";
    }
}
