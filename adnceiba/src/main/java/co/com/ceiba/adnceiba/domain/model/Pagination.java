package co.com.ceiba.adnceiba.domain.model;

public class Pagination {

    private String nombre;
    private String apellido;
    private Integer edad;
    private Integer page;
    private Integer size;
    private String sort;
    

    public Pagination(String nombre, String apellido, Integer edad, Integer page, Integer size, String sort) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.page = page;
        this.size = size;
        this.sort = sort;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    
}
