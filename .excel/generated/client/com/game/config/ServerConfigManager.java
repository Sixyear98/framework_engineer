package com.game.config;

import com.framework.common.config.ConfigManager;
import com.framework.common.config.annotation.ConfigInfo;
import java.lang.Class;
import java.lang.Override;

/**
 * ServerConfigManager。
 *
 * <p>由 Excel 配置生成：{@code properties.xlsx} / Sheet {@code Server}。</p>
 */
@ConfigInfo(
    path = "config/server.properties"
)
public final class ServerConfigManager extends ConfigManager<ServerConfig> {
  private static final ServerConfigManager INSTANCE = new ServerConfigManager();

  private ServerConfigManager() {
  }

  public static ServerConfigManager getInstance() {
    return INSTANCE;
  }

  @Override
  protected Class<ServerConfig> getMapping() {
    return ServerConfig.class;
  }

  @Override
  protected void onElement(ServerConfig element) {
  }

  @Override
  protected void check() {
  }
}
