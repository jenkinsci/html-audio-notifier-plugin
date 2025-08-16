package jenkins.plugins.htmlaudio.app;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import hudson.Extension;


/**
 * Adds the required javascript/html for the html-audio stuff through jelly-pages.
 * 
 * @author Lars Hvile
 */
@Extension
@SuppressFBWarnings(value = "NM_SAME_SIMPLE_NAME_AS_SUPERCLASS", justification = "For compatibility")
public class PageDecorator extends hudson.model.PageDecorator {
}
