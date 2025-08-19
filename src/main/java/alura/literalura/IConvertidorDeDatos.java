package alura.literalura;

public interface IConvertidorDeDatos {
    <T> T getData(String json, Class<T> tClass);
}
