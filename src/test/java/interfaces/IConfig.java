package interfaces;

import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:env.properties"
})
public interface IConfig extends Config {
    @Key("url")
    @DefaultValue("http://172.0.0.1")
    String getUrl();

    @Key("figmaToken")
    String getFigmaToken();
}
