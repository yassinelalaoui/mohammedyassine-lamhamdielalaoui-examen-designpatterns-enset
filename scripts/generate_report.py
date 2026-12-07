from pathlib import Path
from reportlab.lib import colors
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import cm
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, PageBreak, Table, TableStyle, Image, Preformatted
from xml.etree import ElementTree as ET
import textwrap

root = Path(__file__).resolve().parents[1]
out = root / 'docs' / 'report'
out.mkdir(parents=True, exist_ok=True)
pdf = out / 'Mohammed_Yassine_Lamhamdi_El_Alaoui_Rapport_Design_Patterns.pdf'
styles = getSampleStyleSheet()
styles.add(ParagraphStyle(name='BodyFr', parent=styles['BodyText'], fontSize=10, leading=15, spaceAfter=9))
styles.add(ParagraphStyle(name='TitreFr', parent=styles['Heading1'], textColor=colors.HexColor('#17324d'), spaceBefore=16))
def p(s, style='BodyFr'): return Paragraph(s, styles[style])
story = [Spacer(1, 3*cm), p('Université Hassan II de Casablanca<br/>ENSET Mohammedia<br/>GLSID - Design Patterns', 'Title'), Spacer(1, 2*cm), p('Conception et implémentation d’un système de gestion des expéditions', 'Title'), Spacer(1, 2*cm), p('Mohammed Yassine Lamhamdi El Alaoui<br/>Pr. Youssfi<br/>Année universitaire 2026-2027'), PageBreak()]
story += [p('1. Préparation et consignes', 'TitreFr'), p('Le sujet original de deux pages a été lu. Le dépôt GitHub existant est conservé sur la branche main. Java 21.0.6 et Maven 3.9.9 ont été utilisés. La commande mvn clean verify a produit BUILD SUCCESS. Les formalités Google Sheet, Classroom et la visibilité du dépôt relèvent de l’étudiant. Un seul commit local réel a été créé avant la réception du PDF original ; les intervalles de quinze minutes sur trois heures ne sont pas attestés.'), p('2. Conception UML', 'TitreFr'), p('Les sources PlantUML des diagrammes de classes, d’états, de séquence et de packages se trouvent dans docs/uml. Le modèle comporte Colis, Site, Troncon et Expedition. Les politiques tarifaires, états et observateurs sont représentés par des interfaces. Les diagrammes rendus restent à produire.')]
rows = [['Contrainte','Pattern','Participant'],['a','Strategy','TarifStandard, TarifExpress'],['b','Adapter','PolitiqueTarifaireAdapter'],['c','State','EtatPreparation, EtatEnTransit, EtatLivree'],['d','Observer','ExpeditionObserver'],['e','Decorator','SuiviRenforceDecorator, ManutentionSpecialeDecorator'],['f','AspectJ','LoggingAspect'],['g','AspectJ','SecurityAspect']]
t=Table(rows,colWidths=[2*cm,3*cm,11*cm]);t.setStyle(TableStyle([('BACKGROUND',(0,0),(-1,0),colors.HexColor('#17324d')),('TEXTCOLOR',(0,0),(-1,0),colors.white),('GRID',(0,0),(-1,-1),.4,colors.grey),('FONTSIZE',(0,0),(-1,-1),8),('ROWBACKGROUNDS',(0,1),(-1,-1),[colors.white,colors.HexColor('#eef4fb')])]))
story += [t, PageBreak(), p('3. Implémentation Java', 'TitreFr'), p('Strategy : PolitiqueTarifaire.calculerCout abstrait la formule. Standard = 5 + 0,08 × distance + 1,50 × poids ; Express = 10 + 0,12 × distance + 2 × poids. Troncon dépend de l’interface et peut changer de politique.'), p('Adapter : PolitiqueTarifaireAdapter convertit les kilogrammes en grammes par Math.round, puis les centimes en DH. AncienCalculateurDemo est une simulation, non une formule officielle du sujet.'), p('Decorator : SuiviRenforceDecorator ajoute 3 DH et ManutentionSpecialeDecorator 7 DH. Les options se cumulent sur la politique de chaque tronçon.'), p('State : EtatPreparation autorise la modification et l’expédition d’un itinéraire valide. EtatEnTransit autorise la confirmation de livraison. EtatLivree refuse les transitions supplémentaires. Les refus lancent une exception sans changer l’état.'), p('Observer : Expedition notifie les abonnés après une transition réussie. TableauDeBordObserver et ServiceInformationClientObserver sont des simulations locales.'), p('AspectJ : SecurityAspect vérifie le rôle AGENT avant expedier() et confirmerLivraison(). LoggingAspect utilise un conseil Around et consigne le nom et l’issue des méthodes du modèle. Le tissage au chargement est configuré par META-INF/aop.xml et l’agent Java pendant les tests.'), p('4. Tests et rapport', 'TitreFr'), p('mvn clean verify : BUILD SUCCESS, 10 tests exécutés, 10 réussis, 0 échec, 0 erreur, 0 ignoré. Les tests couvrent les tarifs, les options, les états, les observateurs, le refus sans rôle et le refus CLIENT. Le scénario Standard de 2 kg et 350 km donne 36 DH ; les deux options donnent 46 DH. Les rapports détaillés Maven Surefire sont générés dans target/surefire-reports.'), PageBreak(), p('5. Améliorations proposées', 'TitreFr'), p('Builder peut valider progressivement les tronçons avant de livrer une expédition cohérente. Factory peut centraliser la création de tarifs ; elle ne remplace pas la variation de comportement assurée par Strategy. Command peut historiser les opérations d’expédition et de livraison, sans autoriser une annulation contraire aux règles State. Ces trois patterns sont proposés et non implémentés.'), p('6. Proposition JavaFX', 'TitreFr'), p('LogistiqueApplication contient un tableau de bord JavaFX minimal. Le lancement natif et les scénarios graphiques avancés ne sont pas validés ; aucune capture native n’est présentée.'), p('Conclusion', 'TitreFr'), p('Les contraintes de conception a à g possèdent des participants Java et les tests Maven passent. Le rapport reste une synthèse : il ne contient pas les captures d’écran et les rendus UML exigés pour un rendu académique complet. La page de preuves HTML est présente, mais Playwright MCP n’a pas été exécuté.')]
story[-3] = p('LogistiqueApplication fournit une interface JavaFX avec création de colis, ajout de tronçons, trois tarifs, options cumulables, estimation, rôle de démonstration, transitions et journal des événements. La commande mvn javafx:run a démarré sans exception et une capture native du tableau de bord a été créée par Scene.snapshot. Les interactions graphiques restent à valider.')
story[story.index(next(x for x in story if isinstance(x, Paragraph) and 'Les diagrammes rendus restent à produire' in x.text))] = p('Les sources PlantUML des diagrammes de classes, d’états, de séquence et de packages se trouvent dans docs/uml. Les cinq figures sont générées en SVG et PNG. Le modèle comporte Colis, Site, Troncon et Expedition ; les politiques, états et observateurs sont représentés par des interfaces.')
story[story.index(next(x for x in story if isinstance(x, Paragraph) and 'Le rapport reste une synthèse' in x.text))] = p('Les sept contraintes de conception sont implémentées et les tests Maven passent. Ce rapport inclut les diagrammes rendus, les résultats Surefire et une capture native du tableau de bord. Les scénarios graphiques interactifs et les captures Playwright ne sont pas prouvés.')
def figure(name, width, caption):
    path = root / 'docs' / 'uml' / (name + '.png')
    if not path.exists(): return [p('Figure indisponible : ' + name)]
    img = Image(str(path))
    ratio = min(width / img.imageWidth, 19*cm / img.imageHeight)
    img.drawWidth = img.imageWidth * ratio
    img.drawHeight = img.imageHeight * ratio
    return [img, p(caption)]

story += [PageBreak(), p('Annexe A. Diagrammes UML rendus', 'TitreFr')]
story += figure('class-diagram', 16*cm, 'Figure 1. Diagramme de classes : domaine, patterns et aspects.')
story += [PageBreak()]
story += figure('state-diagram', 13*cm, 'Figure 2. Cycle de vie et gardes des transitions.')
story += figure('sequence-expedition', 12*cm, 'Figure 3. Séquence d’une expédition réussie.')
story += [PageBreak()]
story += figure('sequence-refus', 12*cm, 'Figure 4. Refus d’un utilisateur CLIENT.')
story += figure('package-diagram', 11*cm, 'Figure 5. Organisation des packages.')

story += [PageBreak(), p('Annexe B. Résultats Maven Surefire', 'TitreFr')]
reports = sorted((root / 'target' / 'surefire-reports').glob('TEST-*.xml'))
test_rows = [['Suite', 'Tests', 'Échecs', 'Erreurs']]
for report in reports:
    suite = ET.parse(report).getroot()
    test_rows.append([suite.attrib.get('name','').split('.')[-1], suite.attrib.get('tests','?'), suite.attrib.get('failures','?'), suite.attrib.get('errors','?')])
if len(test_rows) > 1:
    table = Table(test_rows, colWidths=[10*cm,2*cm,2*cm,2*cm]); table.setStyle(TableStyle([('BACKGROUND',(0,0),(-1,0),colors.HexColor('#17324d')),('TEXTCOLOR',(0,0),(-1,0),colors.white),('GRID',(0,0),(-1,-1),.5,colors.grey),('FONTSIZE',(0,0),(-1,-1),8)])); story += [table]
story += [p('Source : fichiers XML Surefire générés par la dernière exécution locale de mvn clean verify. Les rapports ne sont pas inclus dans le dépôt Git car target/ est ignoré.')]
story += [PageBreak(), p('Annexe C. Capture native JavaFX', 'TitreFr')]
capture = root / 'docs' / 'screenshots' / '21-javafx-dashboard.png'
if capture.exists():
    image = Image(str(capture), width=16*cm, height=16*cm*760/1050)
    story += [image, p('Figure 6. Tableau de bord JavaFX réel après le démarrage. Cette image prouve l’affichage initial, pas les interactions métier.')]
capture_pyautogui = root / 'docs' / 'screenshots' / '22-javafx-pyautogui.png'
if capture_pyautogui.exists():
    story += [PageBreak(), p('Annexe C. Capture de fenêtre PyAutoGUI', 'TitreFr')]
    story += [Image(str(capture_pyautogui), width=16*cm, height=16*cm*799/1066), p('Figure 7. Fenêtre JavaFX native capturée par PyAutoGUI après activation de la fenêtre ciblée.')]
story += [PageBreak(), p('Annexe D. Extraits du code final', 'TitreFr')]
for title, rel, needles in [
    ('Tarif Standard', 'src/main/java/ma/enset/logistique/strategy/TarifStandard.java', ['calculerCout']),
    ('Adaptateur de l’ancien calculateur', 'src/main/java/ma/enset/logistique/adapter/PolitiqueTarifaireAdapter.java', ['calculerCout']),
    ('Contrôle d’accès AspectJ', 'src/main/java/ma/enset/logistique/aspect/SecurityAspect.java', ['@Before', 'verifier']),
    ('Journalisation AspectJ', 'src/main/java/ma/enset/logistique/aspect/LoggingAspect.java', ['@Around', 'journaliser']),
]:
    story.append(p(title, 'TitreFr'))
    source = (root / rel).read_text(encoding='utf-8').splitlines()
    lines = [line.strip()[:95] for line in source if any(needle in line for needle in needles)]
    for line in lines[:3]: story.append(Preformatted(textwrap.fill(line, 78, break_long_words=True), styles['Code']))
    story.append(p('Source : ' + rel.replace('&','&amp;')))
story[story.index(next(x for x in story if isinstance(x, Paragraph) and '10 tests exécutés' in x.text))] = p('mvn clean verify : BUILD SUCCESS, 12 tests exécutés, 12 réussis, 0 échec, 0 erreur, 0 ignoré. AspectRefusTest vérifie qu’un refus CLIENT est journalisé comme exception sans transition ni notification. Les autres tests couvrent les tarifs, options, états, observateurs et verrouillage tarifaire. Un colis de 2 kg sur 350 km coûte 36 DH au tarif Standard et 46 DH avec les deux options.')
def footer(c, d):
    c.saveState(); c.setFont('Helvetica', 8); c.setFillColor(colors.grey); c.drawString(2*cm, 1.2*cm, 'ENSET GLSID - Design Patterns'); c.drawRightString(19*cm, 1.2*cm, f'Page {d.page}'); c.restoreState()
SimpleDocTemplate(str(pdf), pagesize=A4, leftMargin=2*cm, rightMargin=2*cm, topMargin=1.8*cm, bottomMargin=2*cm).build(story,onFirstPage=footer,onLaterPages=footer)
print(pdf)
