package com.nexus.signal;
import android.app.Activity; import android.os.Bundle; import android.graphics.Color; import android.view.Gravity; import android.widget.*; import android.graphics.Typeface;
public class MainActivity extends Activity {
  LinearLayout root;
  TextView text(String s,int size){ TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.WHITE);t.setGravity(Gravity.CENTER);return t; }
  void add(String s,int size){TextView t=text(s,size);t.setPadding(14,12,14,12);root.addView(t);}
  @Override public void onCreate(Bundle b){super.onCreate(b);root=new LinearLayout(this);root.setOrientation(1);root.setPadding(18,20,18,18);root.setBackgroundColor(Color.rgb(16,24,39));setContentView(root);
    add("NEXUS SIGNAL",28);add("Central de sinais",16);
    Spinner tf=new Spinner(this);String[] frames={"M1","M5","M15"};tf.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,frames));root.addView(tf);
    Spinner market=new Spinner(this);String[] markets={"Forex","OTC"};market.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,markets));root.addView(market);
    EditText asset=new EditText(this);asset.setHint("Ativo (ex.: EUR/USD)");asset.setTextColor(Color.WHITE);asset.setHintTextColor(Color.LTGRAY);root.addView(asset);
    Button b=new Button(this);b.setText("BUSCAR SINAL");root.addView(b);
    TextView result=text("AGUARDANDO\n\nEste protótipo ainda não gera sinais de mercado reais.\n\nSinais automatizados exigem fonte de dados e estratégia testada.",18);result.setPadding(12,35,12,35);root.addView(result);
    add("Histórico: ainda vazio",16);add("Nexus Signal • Protótipo",12);
  }
}
