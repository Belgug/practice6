public class LoggingCheckoutServiceInherited extends CheckoutService {
    @Override
    public String checkout(String orderId) {
        System.out.println("Start checkout");
        String result = super.checkout(orderId);
        System.out.println("End checkout");
        return result;
    }
}
/*
Незалежність від реалізації: делегуємо через публічний метод, не залежимо від внутрішньої структури суперкласу.
можна логувати будь-який об’єкт з потрібним методом, навіть під час виконання (динамічно).
Множинні об’єкти: легко комбінувати кілька “обгорток” (логування + кешування + валідація), що неможливо через одне наслідування.
Мінімальний вплив: оригінальний клас не змінюється, його можна використовувати без обмежень.
 */