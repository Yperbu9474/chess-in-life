package lila.web
package ui

import scalalib.model.Days
import lila.ui.*
import ScalatagsTemplate.{ *, given }

final class TopNav(helpers: Helpers):
  import helpers.{ *, given }

  private def linkTitle(url: String, name: Frag)(using ctx: Context) =
    if ctx.blind then h3(name) else a(href := url)(name)

  def apply(seesClassMenu: Boolean, hasDgt: Boolean)(using ctx: Context) =
    st.nav(id := "topnav", cls := "hover")(
      st.section(
        linkTitle(
          "/",
          frag(
            span(cls := "play")("Play"),
            span(cls := "home")("Chess in Life")
          )
        ),
        div(role := "group")(
          if ctx.noBot then a(href := s"${langHref("/")}?any#hook")(trans.site.createLobbyGame())
          else a(href := "/?any#friend")(trans.site.challengeAFriend()),
          Option.when(ctx.noBot):
            frag(
              a(href := langHref(routes.Tournament.home))("Practice arenas"),
              a(href := langHref(routes.Swiss.home))("Class tournaments"),
              a(href := langHref(routes.Simul.home))("Coach simuls"),
              hasDgt.option(a(href := routes.DgtCtrl.index)(trans.dgt.dgtBoard())),
              (ctx.kid.no && !ctx.me.exists(_.isPatron)).option:
                a(cls := "community-patron mobile-only", href := routes.Plan.index())(trans.patron.donate())
            )
        )
      ),
      Option.when(ctx.noBot):
        val puzzleUrl = langHref(routes.Puzzle.home.url)
        st.section(
          linkTitle(puzzleUrl, trans.site.puzzles()),
          div(role := "group")(
            a(href := puzzleUrl)(trans.site.puzzles()),
            a(href := langHref(routes.Puzzle.themes))(trans.puzzle.puzzleThemes()),
            a(href := routes.Puzzle.dashboard(Days(30), "home", none))(trans.puzzle.puzzleDashboard()),
            a(href := langHref(routes.Puzzle.streak))("Puzzle Streak"),
            a(href := langHref(routes.Storm.home))("Puzzle Storm"),
            a(href := langHref(routes.Racer.home))("Puzzle Racer")
          )
        )
      ,
      st.section(
        linkTitle(routes.Learn.index.url, "Learn"),
        div(role := "group")(
          Option.when(ctx.noBot):
            frag(
              a(href := langHref(routes.Learn.index))(trans.site.chessBasics()),
              a(href := routes.Practice.index)(trans.site.practice()),
              a(href := langHref(routes.Coordinate.home))(trans.coordinates.coordinates()),
              a(href := routes.Main.character)("Chess + Character")
            )
          ,
          a(href := langHref(routes.Study.allDefault()))(trans.site.studyMenu()),
          seesClassMenu.option(a(href := routes.Clas.index)(trans.clas.lichessClasses()))
        )
      ),
      st.section:
        val broadcastUrl = langHref(routes.RelayTour.index())
        frag(
          linkTitle(broadcastUrl, trans.site.watch()),
          div(role := "group")(
            a(href := routes.RelayTour.index())("Chess broadcasts"),
            a(href := langHref(routes.Tv.index))("Chess TV"),
            a(href := routes.Tv.games)(trans.site.currentGames()),
            (ctx.kid.no && ctx.noBot).option(a(href := routes.Streamer.index())(trans.site.streamersMenu())),
            ctx.noBot.option(a(href := langHref(routes.Video.index))(trans.site.videoLibrary()))
          )
        )
      ,
      st.section(
        linkTitle(routes.User.list.url, "Classroom"),
        div(role := "group")(
          a(href := routes.User.list)("Learners"),
          a(href := routes.Main.parents)("Parents"),
          a(href := routes.Main.teachers)("Teachers"),
          a(href := routes.Main.clubs)("Clubs"),
          a(href := routes.Clas.index)("Classes"),
          ctx.me.filter(_ => ctx.kid.no).map(me => a(href := routes.Relation.following(me.username))(trans.site.friends())),
          a(href := routes.Team.home())("Clubs"),
          ctx.kid.no.option(a(href := routes.ForumCateg.index)(trans.site.forum())),
          ctx.kid.no.option(a(href := langHref(routes.Ublog.communityAll()))(trans.site.blog())),
          (ctx.kid.no && ctx.me.exists(_.isPatron))
            .option(a(cls := "community-patron", href := routes.Plan.index())(trans.patron.donate()))
        )
      ),
      st.section(
        linkTitle(routes.UserAnalysis.index.url, trans.site.tools()),
        div(role := "group")(
          a(href := routes.UserAnalysis.index)(trans.site.analysis()),
          a(href := routes.Opening.index())(trans.site.openings()),
          a(href := routes.Editor.index)(trans.site.boardEditor()),
          a(href := routes.Importer.importGame)(trans.site.importGame()),
          a(href := routes.Search.index())(trans.search.advancedSearch())
        )
      )
    )
