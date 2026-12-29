import assert from "node:assert/strict";
import { test } from "node:test";
import { renderToStaticMarkup } from "react-dom/server";

import Home from "./page";

test("baseline page clearly states product workflows are not implemented", () => {
  const markup = renderToStaticMarkup(Home());

  assert.match(markup, /Engineering baseline/);
  assert.match(markup, /Product workflows, research operations, and security controls are not implemented/);
});
