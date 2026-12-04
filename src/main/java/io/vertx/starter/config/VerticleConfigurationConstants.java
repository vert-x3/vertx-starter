/*
 * Copyright (c) 2017-2018 Daniel Petisme
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.vertx.starter.config;

public interface VerticleConfigurationConstants {

  interface Web {
    String HTTP_PORT = "http-port";
    String HTTP_DOMAIN_SOCKET_CONF = "http-domain-socket";
    String HTTP_DOMAIN_SOCKET_ENV = "VERTX_STARTER_HTTP_DOMAIN_SOCKET";
  }

  interface Analytics {
    String ANALYTICS_DIR_CONF = "analytics-dir";
    String ANALYTICS_DIR_ENV = "VERTX_STARTER_ANALYTICS_DIR";
  }
}
