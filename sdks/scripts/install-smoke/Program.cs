using B4N1Web;

var version = AgentBrowser.GetVersion();
if (string.IsNullOrEmpty(version) || version == "unknown")
{
    throw new System.Exception("the installed engine answered no version");
}
System.Console.WriteLine("ok");
