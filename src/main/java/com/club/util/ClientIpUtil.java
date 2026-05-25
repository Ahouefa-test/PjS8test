package com.club.util;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 中文：根据请求头与直连地址解析「客户端」IP，供 {@code journaux_acces.adresse_ip} 等审计使用。
 * <p>
 * Francais : Résolution de l'adresse IP « côté client » pour la journalisation.
 * <p>
 * Ordre utilisé :
 * <ol>
 *   <li>{@code X-Forwarded-For} — enchaînement proxy → navigateur ; on prend la <strong>première</strong> IP (client d'origine).
 *       / 中文：代理链时取列表中第一个 IP（原始客户端）。</li>
 *   <li>{@code X-Real-IP} — souvent renseigné par un reverse proxy (nginx, etc.).
 *       / 中文：常见反向代理单独传递的真实 IP。</li>
 *   <li>{@link HttpServletRequest#getRemoteAddr()} — socket TCP vue par le serveur (dernier saut avant Tomcat).
 *       / 中文：无代理时即为对 Tomcat 的直连来源地址。</li>
 * </ol>
 * Sans proxy, {@code getRemoteAddr()} suffit. Derrière plusieurs proxies, la configuration des en-têtes doit être fiable
 * (sinon l'IP peut être falsifiable par le client si le proxy ne les écrase pas).
 * / 中文：若代理未覆盖这些头，客户端可能伪造 X-Forwarded-For，需在网关侧信任配置。
 */
public final class ClientIpUtil {

    private ClientIpUtil() {
    }

    /**
     * 中文：返回用于日志的客户端 IP 字符串；{@code req} 为 null 时返回空串。
     * Francais : Retourne l'IP cliente pour journalisation ; chaine vide si {@code req} est null.
     */
    public static String resolve(HttpServletRequest req) {
        if (req == null) {
            return "";
        }
        // X-Forwarded-For: client, proxy1, proxy2 — 取第一个 / première IP de la liste
        String xff = req.getHeader("X-Forwarded-For");
        if (xff != null && !xff.isBlank()) {
            int comma = xff.indexOf(',');
            return (comma < 0 ? xff : xff.substring(0, comma)).trim();
        }
        // 反向代理常用 / souvent nginx, etc.
        String xReal = req.getHeader("X-Real-IP");
        if (xReal != null && !xReal.isBlank()) {
            return xReal.trim();
        }
        // 无代理：直连地址 / sans proxy : adresse du socket
        String addr = req.getRemoteAddr();
        return addr == null ? "" : addr;
    }
}
