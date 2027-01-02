/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.net.http.server;

import javaemul.internal.annotations.GwtIncompatible;
import walkingkooka.net.RelativeUrl;
import walkingkooka.net.http.HttpEntity;
import walkingkooka.net.http.HttpMethod;
import walkingkooka.net.http.HttpProtocolVersion;
import walkingkooka.net.http.HttpTransport;
import walkingkooka.reflect.PublicStaticHelper;

public final class HttpRequests implements PublicStaticHelper {

    /**
     * {@see HttpRequestParser#parse}
     */
    public static HttpRequest parse(final HttpTransport transport,
                                    final String request) {
        return HttpRequestParser.parse(
            transport,
            request
        );
    }

    /**
     * Creates a request with {@link HttpMethod#DELETE}
     */
    public static HttpRequest delete(final HttpTransport transport,
                                     final RelativeUrl url,
                                     final HttpProtocolVersion protocolVersion,
                                     final HttpEntity... entities) {
        return value(
            transport,
            HttpMethod.DELETE,
            url,
            protocolVersion,
            entities
        );
    }

    /**
     * {@see FakeHttpRequest}
     */
    public static HttpRequest fake() {
        return new FakeHttpRequest();
    }

    /**
     * Creates a request with {@link HttpMethod#HEAD}
     */
    public static HttpRequest head(final HttpTransport transport,
                                   final RelativeUrl url,
                                   final HttpProtocolVersion protocolVersion,
                                   final HttpEntity entity) {
        return value(
            transport,
            HttpMethod.HEAD,
            url,
            protocolVersion,
            entity
        );
    }

    /**
     * Creates a request with {@link HttpMethod#GET}.
     */
    public static HttpRequest get(final HttpTransport transport,
                                  final RelativeUrl url,
                                  final HttpProtocolVersion protocolVersion,
                                  final HttpEntity entity) {
        return value(
            transport,
            HttpMethod.GET,
            url,
            protocolVersion,
            entity
        );
    }

    /**
     * {@see HttpRequestJakartaServletHttpServletRequest}
     */
    @GwtIncompatible
    public static HttpRequest jakartaServletHttpServletRequest(final jakarta.servlet.http.HttpServletRequest request) {
        return HttpRequestJakartaServletHttpServletRequest.with(request);
    }

    /**
     * {@see HttpRequestJavaxServletHttpServletRequest}
     */
    @GwtIncompatible
    public static HttpRequest javaxServletHttpServletRequest(final javax.servlet.http.HttpServletRequest request) {
        return HttpRequestJavaxServletHttpServletRequest.with(request);
    }

    /**
     * Creates a request with {@link HttpMethod#PATCH}
     */
    public static HttpRequest patch(final HttpTransport transport,
                                    final RelativeUrl url,
                                    final HttpProtocolVersion protocolVersion,
                                    final HttpEntity... entities) {
        return value(
            transport,
            HttpMethod.PATCH,
            url,
            protocolVersion,
            entities
        );
    }

    /**
     * Creates a request with {@link HttpMethod#POST}
     */
    public static HttpRequest post(final HttpTransport transport,
                                   final RelativeUrl url,
                                   final HttpProtocolVersion protocolVersion,
                                   final HttpEntity... entities) {
        return value(
            transport,
            HttpMethod.POST,
            url,
            protocolVersion,
            entities
        );
    }

    /**
     * Creates a request with {@link HttpMethod#PUT}
     */
    public static HttpRequest put(final HttpTransport transport,
                                  final RelativeUrl url,
                                  final HttpProtocolVersion protocolVersion,
                                  final HttpEntity... entities) {
        return value(
            transport,
            HttpMethod.PUT,
            url,
            protocolVersion,
            entities
        );
    }

    /**
     * {@see HttpRequestValue}
     */
    public static HttpRequest value(final HttpTransport transport,
                                    final HttpMethod method,
                                    final RelativeUrl url,
                                    final HttpProtocolVersion protocolVersion,
                                    final HttpEntity... entities) {
        return HttpRequestValue.with(
            transport,
            method,
            url,
            protocolVersion,
            entities
        );
    }

    // PublicStaticHelper...............................................................................................

    /**
     * Stop creation
     */
    private HttpRequests() {
        throw new UnsupportedOperationException();
    }
}
