package view;

import controller.DokumentController;
import model.Dokument;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/**
 * SwingView ofron ndërfaqen grafike të aplikacionit me Swing.
 * GUI është në shqip, funksionale dhe me dizajn të këndshëm (ngjyra/stile).
 */
public class SwingView extends JFrame {

    private final DokumentController controller;

    // ======== Stile (ngjyra / font) ========
    private static final Color NGJYRE_HEADER = new Color(44, 62, 80);      // blu e errët
    private static final Color NGJYRE_PANEL = new Color(245, 246, 250);    // gri e butë
    private static final Color NGJYRE_BUTON = new Color(52, 152, 219);     // blu
    private static final Color NGJYRE_BUTON_HOVER = new Color(41, 128, 185);
    private static final Color NGJYRE_TABEL_HEADER = new Color(236, 240, 241);
    private static final Font FONT_TITULL = new Font("SansSerif", Font.BOLD, 20);
    private static final Font FONT_NORMAL = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font FONT_BOLD = new Font("SansSerif", Font.BOLD, 14);

    // ======== Fusha inputi ========
    private JTextField txtId;
    private JTextField txtTitulli;
    private JTextField txtAutori;
    private JTextField txtData;
    private JTextField txtFjaleKyce;
    private JTextArea txtPershkrimi;

    // ======== Kërkimi ========
    private JComboBox<String> cmbKriteriKerkimit;
    private JTextField txtKerkim;

    // ======== Tabela ========
    private JTable tabela;
    private DefaultTableModel modeliTabeles;

    private JLabel lblStatus;

    public SwingView() {
        controller = new DokumentController();
        inicializoGUI();
        rifreskoTabelen(controller.merrTeGjithaDokumentet());
    }

    private void inicializoGUI() {
        // Look & Feel më i këndshëm
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }

        setTitle("Arkivi i Dokumenteve");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1020, 650);
        setLocationRelativeTo(null);

        JPanel kryesor = new JPanel(new BorderLayout(12, 12));
        kryesor.setBorder(new EmptyBorder(12, 12, 12, 12));
        kryesor.setBackground(Color.WHITE);
        setContentPane(kryesor);

        // ===== Header i stilizuar =====
        JLabel titull = new JLabel("  ARKIVI I DOKUMENTEVE");
        titull.setFont(FONT_TITULL);
        titull.setForeground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NGJYRE_HEADER);
        header.setBorder(new EmptyBorder(12, 8, 12, 8));
        header.add(titull, BorderLayout.WEST);

        kryesor.add(header, BorderLayout.NORTH);

        // ===== Qendra: majtas forma, djathtas tabela =====
        JPanel qendra = new JPanel(new GridLayout(1, 2, 12, 12));
        qendra.setBackground(Color.WHITE);
        kryesor.add(qendra, BorderLayout.CENTER);

        qendra.add(krijoPanelForme());
        qendra.add(krijoPanelTabela());

        // ===== Status =====
        lblStatus = new JLabel("Gati.");
        lblStatus.setFont(FONT_NORMAL);
        lblStatus.setBorder(new EmptyBorder(6, 4, 0, 4));
        kryesor.add(lblStatus, BorderLayout.SOUTH);
    }

    private JPanel krijoPanelForme() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Shto / Menaxho Dokument"));
        panel.setBackground(NGJYRE_PANEL);

        JPanel fusha = new JPanel(new GridBagLayout());
        fusha.setBorder(new EmptyBorder(10, 10, 10, 10));
        fusha.setBackground(NGJYRE_PANEL);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        txtId = new JTextField();
        txtTitulli = new JTextField();
        txtAutori = new JTextField();
        txtData = new JTextField();
        txtFjaleKyce = new JTextField();
        txtPershkrimi = new JTextArea(5, 20);
        txtPershkrimi.setLineWrap(true);
        txtPershkrimi.setWrapStyleWord(true);
        txtPershkrimi.setFont(FONT_NORMAL);

        // Vendos font normal në fusha
        vendosFontNormal(txtId, txtTitulli, txtAutori, txtData, txtFjaleKyce);

        int r = 0;
        vendosRresht(fusha, gbc, r++, "ID:", txtId);
        vendosRresht(fusha, gbc, r++, "Titulli:", txtTitulli);
        vendosRresht(fusha, gbc, r++, "Autori:", txtAutori);
        vendosRresht(fusha, gbc, r++, "Data (YYYY-MM-DD):", txtData);
        vendosRresht(fusha, gbc, r++, "Fjalë kyçe (me presje):", txtFjaleKyce);

        // Përshkrimi me scroll
        gbc.gridx = 0; gbc.gridy = r; gbc.weightx = 0; gbc.gridwidth = 1;
        JLabel lblPershkrimi = new JLabel("Përshkrimi:");
        lblPershkrimi.setFont(FONT_NORMAL);
        fusha.add(lblPershkrimi, gbc);

        gbc.gridx = 1; gbc.gridy = r; gbc.weightx = 1; gbc.gridwidth = 2;
        JScrollPane sp = new JScrollPane(txtPershkrimi);
        fusha.add(sp, gbc);

        panel.add(fusha, BorderLayout.CENTER);

        // ===== Butonat =====
        JPanel butona = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        butona.setBackground(NGJYRE_PANEL);

        JButton btnShto = krijoButon("Shto Dokument");
        JButton btnShtoVersion = krijoButon("Shto Version");
        JButton btnPastro = krijoButon("Pastro Fushat");

        btnShto.addActionListener(e -> veprimShtoDokument());
        btnShtoVersion.addActionListener(e -> veprimShtoVersion());
        btnPastro.addActionListener(e -> pastroFushat());

        butona.add(btnShto);
        butona.add(btnShtoVersion);
        butona.add(btnPastro);

        panel.add(butona, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel krijoPanelTabela() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Lista e Dokumenteve"));
        panel.setBackground(NGJYRE_PANEL);

        // ===== Panel kërkimi =====
        JPanel kerkimi = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        kerkimi.setBackground(NGJYRE_PANEL);

        cmbKriteriKerkimit = new JComboBox<>(new String[]{"Autori", "Data", "Fjalë kyçe"});
        cmbKriteriKerkimit.setFont(FONT_NORMAL);

        txtKerkim = new JTextField(18);
        txtKerkim.setFont(FONT_NORMAL);

        JButton btnKerkim = krijoButon("Kërko");
        JButton btnRifresko = krijoButon("Rifresko");
        JButton btnFshi = krijoButon("Fshi të zgjedhurin");

        btnKerkim.addActionListener(e -> veprimKerkim());
        btnRifresko.addActionListener(e -> rifreskoTabelen(controller.merrTeGjithaDokumentet()));
        btnFshi.addActionListener(e -> veprimFshiDokument());

        JLabel lblK = new JLabel("Kërko sipas:");
        lblK.setFont(FONT_NORMAL);

        kerkimi.add(lblK);
        kerkimi.add(cmbKriteriKerkimit);
        kerkimi.add(txtKerkim);
        kerkimi.add(btnKerkim);
        kerkimi.add(btnRifresko);
        kerkimi.add(btnFshi);

        panel.add(kerkimi, BorderLayout.NORTH);

        // ===== Tabela =====
        modeliTabeles = new DefaultTableModel(
                new Object[]{"ID", "Titulli", "Autori", "Data", "Fjalë kyçe", "Nr. Versioneve"}, 0
        ) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

        tabela = new JTable(modeliTabeles);
        tabela.setRowHeight(26);
        tabela.setFont(FONT_NORMAL);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Header i tabelës
        tabela.getTableHeader().setFont(FONT_BOLD);
        tabela.getTableHeader().setBackground(NGJYRE_TABEL_HEADER);
        tabela.getTableHeader().setOpaque(true);

        // Rreshta alternativë (striped)
        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {

                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                } else {
                    c.setBackground(new Color(205, 230, 255));
                }
                return c;
            }
        });

        panel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        return panel;
    }

    // ====== Veprime ======

    private void veprimShtoDokument() {
        try {
            String idStr = txtId.getText().trim();
            String titulli = txtTitulli.getText().trim();
            String autori = txtAutori.getText().trim();
            String data = txtData.getText().trim();
            String fk = txtFjaleKyce.getText().trim();
            String pershkrimi = txtPershkrimi.getText().trim();

            // Validim bazë
            if (idStr.isEmpty() || titulli.isEmpty() || autori.isEmpty() || data.isEmpty()) {
                mesazhGabim("Plotësoni ID, Titullin, Autorin dhe Datën.");
                return;
            }

            int id = Integer.parseInt(idStr);

            ArrayList<String> fjaletKyce = new ArrayList<>();
            if (!fk.isEmpty()) {
                for (String s : fk.split(",")) {
                    String t = s.trim();
                    if (!t.isEmpty()) fjaletKyce.add(t);
                }
            }

            controller.shtoDokument(id, titulli, autori, data, fjaletKyce, pershkrimi);

            lblStatus.setText("Dokumenti u shtua me sukses (ID: " + id + ").");
            rifreskoTabelen(controller.merrTeGjithaDokumentet());
            pastroFushat();

        } catch (NumberFormatException ex) {
            mesazhGabim("ID duhet të jetë numër.");
        } catch (Exception ex) {
            mesazhGabim("Ndodhi një gabim gjatë shtimit të dokumentit.");
        }
    }

    private void veprimFshiDokument() {
        Integer id = merrIdNgaRreshtiZgjedhur();
        if (id == null) {
            mesazhGabim("Zgjidhni një dokument nga tabela për ta fshirë.");
            return;
        }

        int konfirmim = JOptionPane.showConfirmDialog(
                this,
                "A jeni i sigurt që doni ta fshini dokumentin me ID: " + id + "?",
                "Konfirmim Fshirje",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmim == JOptionPane.YES_OPTION) {
            boolean uFshi = controller.fshiDokument(id);
            if (uFshi) {
                lblStatus.setText("Dokumenti u fshi me sukses (ID: " + id + ").");
                rifreskoTabelen(controller.merrTeGjithaDokumentet());
            } else {
                mesazhGabim("Nuk u gjet dokument me këtë ID.");
            }
        }
    }

    private void veprimKerkim() {
        String kriteri = (String) cmbKriteriKerkimit.getSelectedItem();
        String teksti = txtKerkim.getText().trim();

        if (teksti.isEmpty()) {
            mesazhGabim("Shkruani një vlerë për kërkim.");
            return;
        }

        ArrayList<Dokument> rezultate;
        if ("Autori".equals(kriteri)) {
            rezultate = controller.kerkoSipasAutorit(teksti);
        } else if ("Data".equals(kriteri)) {
            rezultate = controller.kerkoSipasDates(teksti);
        } else {
            rezultate = controller.kerkoSipasFjaleveKyce(teksti);
        }

        lblStatus.setText("U gjetën " + rezultate.size() + " dokument(e).");
        rifreskoTabelen(rezultate);
    }

    private void veprimShtoVersion() {
        Integer id = merrIdNgaRreshtiZgjedhur();
        if (id == null) {
            mesazhGabim("Zgjidhni një dokument nga tabela për t’i shtuar version.");
            return;
        }

        String permbajtja = JOptionPane.showInputDialog(this, "Shkruani përmbajtjen e versionit:");
        if (permbajtja == null || permbajtja.trim().isEmpty()) {
            mesazhGabim("Përmbajtja nuk mund të jetë bosh.");
            return;
        }

        String dataRuajtjes = JOptionPane.showInputDialog(this, "Shkruani datën e ruajtjes (YYYY-MM-DD):");
        if (dataRuajtjes == null || dataRuajtjes.trim().isEmpty()) {
            mesazhGabim("Data e ruajtjes nuk mund të jetë bosh.");
            return;
        }

        boolean uShtua = controller.shtoVersion(id, permbajtja.trim(), dataRuajtjes.trim());
        if (uShtua) {
            lblStatus.setText("Versioni u shtua me sukses për dokumentin ID: " + id + ".");
            rifreskoTabelen(controller.merrTeGjithaDokumentet());
        } else {
            mesazhGabim("Nuk u gjet dokumenti për të shtuar version.");
        }
    }

    // ====== Ndihmëse UI ======

    private JButton krijoButon(String tekst) {
        JButton btn = new JButton(tekst);
        btn.setBackground(NGJYRE_BUTON);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(FONT_NORMAL);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(NGJYRE_BUTON_HOVER); }
            @Override public void mouseExited(MouseEvent e) { btn.setBackground(NGJYRE_BUTON); }
        });

        return btn;
    }

    private void vendosRresht(JPanel p, GridBagConstraints gbc, int rreshti, String etiketa, JComponent fusha) {
        gbc.gridx = 0; gbc.gridy = rreshti; gbc.weightx = 0; gbc.gridwidth = 1;
        JLabel lbl = new JLabel(etiketa);
        lbl.setFont(FONT_NORMAL);
        p.add(lbl, gbc);

        gbc.gridx = 1; gbc.gridy = rreshti; gbc.weightx = 1; gbc.gridwidth = 2;
        p.add(fusha, gbc);
    }

    private void vendosFontNormal(JComponent... comps) {
        for (JComponent c : comps) {
            c.setFont(FONT_NORMAL);
        }
    }

    private Integer merrIdNgaRreshtiZgjedhur() {
        int r = tabela.getSelectedRow();
        if (r < 0) return null;
        Object v = modeliTabeles.getValueAt(r, 0);
        try {
            return (v instanceof Integer) ? (Integer) v : Integer.parseInt(v.toString());
        } catch (Exception e) {
            return null;
        }
    }

    private void rifreskoTabelen(ArrayList<Dokument> lista) {
        modeliTabeles.setRowCount(0);
        for (Dokument d : lista) {
            String fk = String.join(", ", d.getMetadata().getFjaletKyce());
            modeliTabeles.addRow(new Object[]{
                    d.getId(),
                    d.getTitulli(),
                    d.getMetadata().getAutori(),
                    d.getMetadata().getDataKrijimit(),
                    fk,
                    d.getNumriVersioneve()
            });
        }
    }

    private void pastroFushat() {
        txtId.setText("");
        txtTitulli.setText("");
        txtAutori.setText("");
        txtData.setText("");
        txtFjaleKyce.setText("");
        txtPershkrimi.setText("");
        lblStatus.setText("Fushat u pastruan.");
    }

    private void mesazhGabim(String mesazhi) {
        JOptionPane.showMessageDialog(this, mesazhi, "Gabim", JOptionPane.ERROR_MESSAGE);
        lblStatus.setText("Gabim: " + mesazhi);
    }
}
