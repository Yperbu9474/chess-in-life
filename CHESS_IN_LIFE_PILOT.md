# Chess in Life pilot notes

This fork starts from the open-source Lichess web app and is being adapted into
**Chess in Life**: a child-safe chess learning platform that teaches chess skills
alongside wisdom and character.

## License baseline

The upstream Lichess web app (`lichess-org/lila`) is licensed under the GNU
Affero General Public License v3 or later. This fork must keep license notices
and should publish source code for deployed modifications.

Do not reuse Lichess-only branding assets for Chess in Life production branding.
Create Chess in Life logos, icons, app images, and marketing assets separately.

## First safety changes made

- The whole web app now defaults to Kid Mode in `modules/api/src/main/Context.scala`.
- Server-side voice chat is disabled globally.
- Microphone-based voice move input is disabled in `modules/pref/src/main/Pref.scala`.
- Private message inbox/conversation/search/unread endpoints are wrapped in
  `NotForKids` in `app/controllers/Msg.scala`.
- Existing Lichess child-safety gates now hide/block many community surfaces:
  public chats, forums, community blogs, streamer pages, coach marketplace,
  image uploads, and public communication affordances.
- Homepage copy, nav labels, site name, icon choice, favicon/app icons, logo
  image contents, and colors have started moving toward Chess in Life branding.
- Parent, teacher, club, and character landing routes have been added:
  `/parents`, `/teachers`, `/clubs`, and `/character`.

## Next work

1. Have a designer replace the temporary generated Chess in Life icon with final original assets.
2. Build parent consent and parent dashboard.
3. Build teacher/classroom dashboard.
4. Add Proverbs-based lesson/curriculum pages.
5. Audit every route for child safety, especially teams, tournaments, studies,
   broadcasts, videos, profiles, and user search.
6. Add automated tests for no chat, no voice chat, no private messaging, no
   forums/blogs, and no adult community links in pilot mode.
