package pe.edu.unap.cercadeti;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Cerca de Ti: muestra la interfaz del recomendador (assets/index.html).
 * El modelo item-based entrenado viene dentro del HTML y las recomendaciones
 * se calculan en el teléfono, sin conexión.
 */
public class MainActivity extends Activity {

    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);      // la app calcula las recomendaciones en JavaScript
        s.setDomStorageEnabled(true);      // guarda tus gustos y lugares guardados
        s.setAllowFileAccess(true);

        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                // Enlaces externos (por ejemplo "Cómo llegar" en Google Maps) se abren fuera de la app
                if (!"file".equals(uri.getScheme())) {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri));
                    return true;
                }
                return false;
            }
        });

        if (savedInstanceState != null) {
            web.restoreState(savedInstanceState);
        } else {
            web.loadUrl("file:///android_asset/index.html");
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        web.saveState(outState);
    }

    @Override
    public void onBackPressed() {
        // El botón atrás del teléfono vuelve a la pantalla anterior de la app (por ejemplo, del detalle a Inicio)
        web.evaluateJavascript(
            "(function(){var b=document.querySelector('[data-act=atras]');if(b){b.click();return 'ok';}" +
            "var t=document.querySelector('nav [data-v=inicio]');" +
            "if(t&&t.getAttribute('aria-current')!=='page'){t.click();return 'ok';}return 'salir';})()",
            res -> { if (res != null && res.contains("salir")) MainActivity.super.onBackPressed(); });
    }
}
