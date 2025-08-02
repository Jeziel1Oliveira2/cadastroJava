package verificacao;
import user.User;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Verificacao extends User {
    String regexPassword = "^(?=.*[A-Z])(?=.*[0-9]).+$";
    String regexName = "^(?=.*[0-9]).+$";
    String regexLastName = "^(?=.*[0-9]).+$";

    public Verificacao(String name, String lastName, String email, String password) {
        super(name, lastName, email, password);
    }

    public String verificacaoName(String userName) {
        Pattern pattern = Pattern.compile(regexName);
        Matcher matcher = pattern.matcher(userName);
        if (matcher.find()) {
            return "Nome invalido pois possui valores numéricos";
        } else {
            setName(userName);
            return "O nome " + getName() + " foi adcionado corretamente";
        }
    };

    public String verificacaoLastName(String userLastName) {
        Pattern pattern = Pattern.compile(regexLastName);
        Matcher matcher = pattern.matcher(userLastName);
        if (matcher.find()) {
            return "Sobrenome inválido pois possui valores numéricos";
        } else {
            setLastName(userLastName);
            return "O sobrenome " + getLastName() + " foi adcionado corretamente";
        }
    };

    public String verificacaoPassword(String userPassword) {
        Pattern pattern = Pattern.compile(regexPassword);
        Matcher matcher = pattern.matcher(userPassword);
        if (matcher.find()) {
            setPassword(userPassword);
            return "A senha " + getPassword() + " foi adcionado corretamente";
        } else {
            return "Senha invalida pois nao atende aos requisitos: " +
                    "Pelo menos uma letra Maiúscula e um números";
        }
    };

    public String verificacaoEmail (String userEmail){
        if (userEmail.contains("@")) {
            setEmail(userEmail);
            return "Email validado." + getEmail();
        }
        return "Email invalido. Por favor repita.";
    };
}
