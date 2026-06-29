package views.lobby

import lila.app.UiEnv.{ *, given }
import lila.app.mashup.Preload.Homepage

object home:

  def apply(@annotation.nowarn homepage: Homepage)(using ctx: Context) =
    Page("")
      .copy(fullTitle = s"$siteName • Chess, wisdom, and character for kids".some)
      .i18n(_.variant)
      .css("lobby")
      .graph(
        OpenGraph(
          image = none,
          title = "Chess in Life",
          url = netBaseUrl.into(Url),
          description = "A kid-friendly chess learning platform that connects chess skills with wisdom and character."
        )
      )
      .hrefLangs(lila.ui.LangPath("/")):
        main(cls := "cil-home")(
          st.section(cls := "cil-hero")(
            div(cls := "cil-hero__copy")(
              div(cls := "cil-kicker")("A safe chess journey for children everywhere"),
              h1("Learn chess. Grow in wisdom. Practice character."),
              p(
                "Chess in Life helps kids build chess skill and real-life character through lessons inspired by Proverbs."
              ),
              div(cls := "cil-actions")(
                a(cls := "button button-metal cil-primary", href := routes.Learn.index)("Start a lesson"),
                a(cls := "button cil-secondary", href := routes.Main.parents)("For parents"),
                a(cls := "button cil-secondary", href := routes.Main.teachers)("For teachers")
              ),
              div(cls := "cil-safety-pill")("Kid-safe pilot: no public chat, no voice chat, no forums, no private child messaging")
            ),
            div(cls := "cil-board-card", aria.label := "Chess in Life board illustration")(
              div(cls := "cil-board"):
                (0 until 64).map: i =>
                  val piece = i match
                    case 3  => "♛"
                    case 4  => "♚"
                    case 11 => "♟"
                    case 12 => "♟"
                    case 27 => "♞"
                    case 36 => "♙"
                    case 44 => "♙"
                    case 52 => "♔"
                    case 59 => "♕"
                    case _  => ""
                  span(cls := List("cil-square" -> true, "cil-square--dark" -> ((i + i / 8) % 2 == 1)))(piece)
              ,
              div(cls := "cil-board-card__lesson")(
                strong("Today’s character move"),
                span("Pause. Think. Choose wisdom.")
              )
            )
          ),
          st.section(cls := "cil-path")(
            div(cls := "cil-path-card")(
              iconTag(Icon.Book),
              h2("Chess lessons"),
              p("Basics, tactics, puzzles, practice games, and guided improvement.")
            ),
            div(cls := "cil-path-card")(
              iconTag(Icon.Heart),
              h2("Character traits"),
              p("Wisdom, patience, humility, diligence, honesty, courage, and self-control.")
            ),
            div(cls := "cil-path-card")(
              iconTag(Icon.GraduateCap),
              h2("Classrooms"),
              p("Teacher-managed student accounts, assignments, and progress reports.")
            ),
            div(cls := "cil-path-card")(
              iconTag(Icon.Group),
              h2("Clubs"),
              p("Supervised clubs for schools, churches, homeschool groups, and youth programs.")
            )
          ),
          st.section(cls := "cil-panel-grid")(
            div(cls := "cil-panel cil-panel--gold")(
              h2("For parents"),
              p("Consent, safety, child accounts, lesson visibility, and progress tracking."),
              a(href := routes.Main.parents)("Parent overview →")
            ),
            div(cls := "cil-panel cil-panel--green")(
              h2("For teachers"),
              p("Create classes, guide learners, assign practice, and watch growth."),
              a(href := routes.Clas.index)("Open classes →")
            ),
            div(cls := "cil-panel cil-panel--blue")(
              h2("Chess + Proverbs"),
              p("Each learning path connects a chess decision with a real-life character habit."),
              a(href := routes.Main.character)("See character path →")
            )
          ),
          st.section(cls := "cil-footer-links")(
            a(href := "/about")("About Chess in Life"),
            a(href := routes.Main.clubs)("Clubs"),
            a(href := routes.Main.character)("Character path"),
            a(href := "/contact")(trans.contact.contact()),
            a(href := "/source")(trans.site.sourceCode())
          )
        )
