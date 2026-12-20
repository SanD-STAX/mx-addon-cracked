/*
 * [去混淆] 原类: a.a.a.a.a.b.i
 * [去混淆] 新类: mx.addon.eventbus.NoLambdaListenerException
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.eventbus;

public class NoLambdaListenerException extends RuntimeException {

    public NoLambdaListenerException(Class klass) {
        super("No registered lambda listener for '" + klass.getName() + "'.");
    }
}
